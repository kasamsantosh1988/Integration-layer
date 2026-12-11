package com.rsa.integrationengine.cors;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import com.rsa.integrationengine.util.CommonUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


@Component
public class DynamicCorsFilter extends OncePerRequestFilter {

	private static final Logger LOGGER = LogManager.getRootLogger();
	@Value("${allowedOrigins}")
	String configuredOrigins;


	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String origin = request.getHeader("Origin");
		List<String> allowedOrigins = CommonUtil.parseAllowedOrigins(configuredOrigins);
		if (!isAllowed(origin, allowedOrigins)) {
			response.setStatus(HttpServletResponse.SC_FORBIDDEN);
			response.getWriter().write("CORS Origin Denied");
			return;
		}
		if (origin != null) {
			response.setHeader("Access-Control-Allow-Origin", origin);
			response.setHeader("Vary", "Origin");
			response.setHeader("Access-Control-Allow-Methods", "GET,POST,OPTIONS");
			response.setHeader("Access-Control-Allow-Headers", "*");
			response.setHeader("Access-Control-Allow-Credentials", "true");
		}
		if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
			filterChain.doFilter(request, response);
			return;
		}
		filterChain.doFilter(request, response);
		LOGGER.info("Origin = " + origin);
		LOGGER.info("Allowed Origins = " + allowedOrigins);
	}

	public boolean isAllowed(String origin, List<String> patterns) {
		if (origin == null || origin.trim().isEmpty()) {
			return true;
		}
		if (patterns == null || patterns.isEmpty()) {
			LOGGER.error("No allowed origins configured");
			return false;
		}
		for (String pattern : patterns) {
			String regex = pattern.replace(".", "\\.").replace("*", ".*");

			if (Pattern.compile(regex, Pattern.CASE_INSENSITIVE)
					.matcher(origin)
					.matches()) {
				return true;
			}
		}
		return false;
	}


}