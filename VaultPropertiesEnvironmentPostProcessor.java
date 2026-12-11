package com.rsa.pie.config.vault;

import org.apache.commons.logging.Log;
import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.context.config.ConfigDataEnvironmentPostProcessor;
import org.springframework.boot.logging.DeferredLogFactory;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.PropertySource;

import java.util.*;
import java.util.function.Function;

/**
 * Loads secret property values from HashiCorp Vault at start-up, before any bean is created.
 * <p>
 * Any property whose value starts with {@code vault:} is a reference, not a value:
 * <pre>
 * spring.datasource.password=vault:                 # Vault field with the same name: "spring.datasource.password"
 * rsa.api-key=vault:rsa_api_key                     # Vault field "rsa_api_key" in the default secret
 * mibl.d2c.api-key=vault:tstrskv/mibl_uat#apikey    # field "apikey" in another secret
 * </pre>
 * The default secret is {@code hashicorp.vault.config.path} (for example {@code tstrskv/pie_config_uat}); its first
 * segment is the KV mount. Values are read once and put in a property source ahead of application.properties, so
 * {@code @Value}, {@code @ConfigurationProperties}, {@code ${...}} placeholders and DataSource settings all see the
 * real value. A reference that Vault cannot resolve stops start-up and names the property (never the value).
 * <p>
 * The Vault login itself ({@code hashicorp.vault.uri}, {@code hashicorp.vault.roleid}, {@code hashicorp.vault.secretid})
 * cannot come from Vault: supply it as environment variables ({@code HASHICORP_VAULT_URI}, {@code HASHICORP_VAULT_ROLEID},
 * {@code HASHICORP_VAULT_SECRETID}) or JVM {@code -D} options, not from the properties file.
 * <p>
 * Registered in {@code META-INF/spring.factories}. The existing HashiCorp key-store client for Bima Sugam keys is
 * not affected.
 */
public class VaultPropertiesEnvironmentPostProcessor implements EnvironmentPostProcessor, Ordered {

    static final String PREFIX = "vault:";
    public static final String PROPERTY_SOURCE_NAME = "hashicorpVaultProperties";

    private static final String URI = "hashicorp.vault.uri";
    private static final String ROLE_ID = "hashicorp.vault.roleid";
    private static final String SECRET_ID = "hashicorp.vault.secretid";
    private static final String CONFIG_PATH = "hashicorp.vault.config.path";
    private static final String KV_VERSION = "hashicorp.vault.kv-version";

    private final Log log;

    public VaultPropertiesEnvironmentPostProcessor(DeferredLogFactory logFactory) {
        this.log = logFactory.getLog(VaultPropertiesEnvironmentPostProcessor.class);
    }

    /** Right after application.properties / yml are loaded. */
    @Override
    public int getOrder() {
        return ConfigDataEnvironmentPostProcessor.ORDER + 1;
    }

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        Map<String, VaultRef> refs = findReferences(environment);
        if (refs.isEmpty()) {
            return;
        }
        VaultSecretReader reader = VaultSecretReader.connect(settings(environment));
        try {
            apply(environment, refs, reader::read);
        } finally {
            reader.close();
        }
    }

    /** Resolves the references with {@code readSecret} (path → all fields) and adds them ahead of every other source. */
    void apply(ConfigurableEnvironment environment, Map<String, VaultRef> refs,
               Function<String, Map<String, Object>> readSecret) {
        String defaultPath = environment.getProperty(CONFIG_PATH);
        Map<String, Map<String, Object>> secrets = new HashMap<>();
        Map<String, Object> resolved = new LinkedHashMap<>();
        List<String> missing = new ArrayList<>();

        for (Map.Entry<String, VaultRef> e : refs.entrySet()) {
            String property = e.getKey();
            VaultRef ref = e.getValue();
            String path = ref.path() != null ? ref.path() : defaultPath;
            if (path == null || path.isBlank()) {
                missing.add(property + " (no path: set " + CONFIG_PATH + " or use vault:<path>#<field>)");
                continue;
            }
            Map<String, Object> fields = secrets.computeIfAbsent(path, readSecret);
            String field = ref.field() != null ? ref.field() : property;
            Object value = fields == null ? null : fields.get(field);
            if (value == null) {
                missing.add(property + " (field '" + field + "' in " + path + ")");
            } else {
                resolved.put(property, String.valueOf(value));
            }
        }
        if (!missing.isEmpty()) {
            throw new IllegalStateException("Properties marked vault: could not be loaded from Vault: " + missing);
        }
        environment.getPropertySources().addFirst(new MapPropertySource(PROPERTY_SOURCE_NAME, resolved));
        log.info("Loaded " + resolved.size() + " properties from Vault: " + resolved.keySet());
    }

    /**
     * Every property whose effective (highest-precedence) raw value starts with {@code vault:}. A real value set in
     * a higher source (environment variable, -D option) wins and is not looked up.
     */
    static Map<String, VaultRef> findReferences(ConfigurableEnvironment environment) {
        Set<String> seen = new HashSet<>();
        Map<String, VaultRef> refs = new TreeMap<>();
        for (PropertySource<?> source : environment.getPropertySources()) {
            if (!(source instanceof EnumerablePropertySource<?> enumerable)) {
                continue;
            }
            for (String name : enumerable.getPropertyNames()) {
                if (!seen.add(name)) {
                    continue; // a higher-precedence source already decided this property
                }
                Object raw = enumerable.getProperty(name);
                if (raw != null && raw.toString().trim().startsWith(PREFIX)) {
                    refs.put(name, VaultRef.parse(raw.toString().trim().substring(PREFIX.length())));
                }
            }
        }
        return refs;
    }

    private VaultSecretReader.Settings settings(ConfigurableEnvironment env) {
        List<String> problems = new ArrayList<>();
        String uri = required(env, URI, problems);
        String roleId = required(env, ROLE_ID, problems);
        String secretId = required(env, SECRET_ID, problems);
        if (!problems.isEmpty()) {
            throw new IllegalStateException("Properties use vault: but the Vault login is not configured: " + problems
                    + ". Set them as environment variables or -D options.");
        }
        warnIfFromFile(env, ROLE_ID);
        warnIfFromFile(env, SECRET_ID);
        if (uri.startsWith("http://")) {
            log.warn("Vault URI is plain HTTP: the AppRole secret-id, the token and the secrets travel unencrypted. Use https://");
        }
        int kvVersion = Integer.parseInt(env.getProperty(KV_VERSION, "2"));
        return new VaultSecretReader.Settings(uri, roleId, secretId, kvVersion);
    }

    private static String required(ConfigurableEnvironment env, String key, List<String> problems) {
        String value = env.getProperty(key);
        if (value == null || value.isBlank() || value.startsWith(PREFIX)) {
            problems.add(key);
        }
        return value;
    }

    /** The secret-id in application.properties is exactly what the security review flagged. */
    private void warnIfFromFile(ConfigurableEnvironment env, String key) {
        for (PropertySource<?> source : env.getPropertySources()) {
            if (source.containsProperty(key)) {
                if (source.getName().contains("Config resource") || source.getName().contains("applicationConfig")) {
                    log.warn(key + " is read from " + source.getName()
                            + "; move it to an environment variable so no secret stays in the properties file");
                }
                return;
            }
        }
    }

    /** {@code vault:} → same-name field, {@code vault:field}, {@code vault:mount/path#field}. */
    record VaultRef(String path, String field) {
        static VaultRef parse(String spec) {
            String s = spec.trim();
            if (s.isEmpty()) {
                return new VaultRef(null, null);
            }
            int hash = s.lastIndexOf('#');
            if (hash >= 0) {
                return new VaultRef(s.substring(0, hash), hash + 1 < s.length() ? s.substring(hash + 1) : null);
            }
            return new VaultRef(null, s);
        }
    }
}
