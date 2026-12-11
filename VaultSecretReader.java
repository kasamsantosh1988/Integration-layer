package com.rsa.pie.config.vault;

import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.vault.authentication.AppRoleAuthentication;
import org.springframework.vault.authentication.AppRoleAuthenticationOptions;
import org.springframework.vault.authentication.AppRoleAuthenticationOptions.RoleId;
import org.springframework.vault.authentication.AppRoleAuthenticationOptions.SecretId;
import org.springframework.vault.authentication.SimpleSessionManager;
import org.springframework.vault.client.ClientHttpRequestFactoryFactory;
import org.springframework.vault.client.VaultClients;
import org.springframework.vault.client.VaultEndpoint;
import org.springframework.vault.core.VaultKeyValueOperationsSupport.KeyValueBackend;
import org.springframework.vault.core.VaultTemplate;
import org.springframework.vault.support.ClientOptions;
import org.springframework.vault.support.SslConfiguration;
import org.springframework.vault.support.VaultResponse;
import org.springframework.web.client.RestOperations;

import java.net.URI;
import java.util.Map;

/**
 * Reads whole KV secrets from HashiCorp Vault with an AppRole login. Used only during start-up, before the
 * Spring context exists, so it builds its own Spring Vault client and logs out when done.
 */
final class VaultSecretReader implements AutoCloseable {

    record Settings(String uri, String roleId, String secretId, int kvVersion) {
    }

    private final VaultTemplate template;
    private final KeyValueBackend backend;

    private VaultSecretReader(VaultTemplate template, KeyValueBackend backend) {
        this.template = template;
        this.backend = backend;
    }

    static VaultSecretReader connect(Settings settings) {
        try {
            VaultEndpoint endpoint = VaultEndpoint.from(URI.create(settings.uri()));
            ClientHttpRequestFactory requestFactory =
                    ClientHttpRequestFactoryFactory.create(new ClientOptions(), SslConfiguration.unconfigured());
            RestOperations rest = VaultClients.createRestTemplate(endpoint, requestFactory);
            AppRoleAuthenticationOptions options = AppRoleAuthenticationOptions.builder()
                    .roleId(RoleId.provided(settings.roleId()))
                    .secretId(SecretId.provided(settings.secretId()))
                    .build();
            VaultTemplate template = new VaultTemplate(endpoint, requestFactory,
                    new SimpleSessionManager(new AppRoleAuthentication(options, rest)));
            return new VaultSecretReader(template, settings.kvVersion() == 1 ? KeyValueBackend.KV_1 : KeyValueBackend.KV_2);
        } catch (RuntimeException e) {
            throw new IllegalStateException("Cannot connect to Vault at " + settings.uri() + ": " + e.getMessage(), e);
        }
    }

    /** All fields of {@code mount/secret} (the first path segment is the KV mount); empty when the secret is absent. */
    Map<String, Object> read(String path) {
        String trimmed = path.replaceAll("^/+|/+$", "");
        int slash = trimmed.indexOf('/');
        if (slash < 0) {
            throw new IllegalStateException("Vault path must be '<mount>/<secret>', got '" + path + "'");
        }
        try {
            VaultResponse response = template.opsForKeyValue(trimmed.substring(0, slash), backend)
                    .get(trimmed.substring(slash + 1));
            return response == null || response.getData() == null ? Map.of() : response.getData();
        } catch (RuntimeException e) {
            throw new IllegalStateException("Cannot read Vault secret '" + trimmed + "': " + e.getMessage(), e);
        }
    }

    /** Revokes the start-up token; it is not needed after the properties are loaded. */
    @Override
    public void close() {
        try {
            template.doWithSession(rest -> rest.postForObject("auth/token/revoke-self", null, Map.class));
        } catch (RuntimeException ignored) {
            // the token expires on its own TTL anyway
        }
    }
}
