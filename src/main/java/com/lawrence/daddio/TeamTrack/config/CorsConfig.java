package com.lawrence.daddio.TeamTrack.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * Global CORS rules, driven by the {@code cors.*} properties in application.properties.
 * Picked up by Spring Security via {@code .cors(Customizer.withDefaults())} in {@link SecurityConfig}.
 */
@Configuration
public class CorsConfig {

    @Bean
    CorsConfigurationSource corsConfigurationSource(
            @Value("${cors.allowed-origins}") List<String> allowedOrigins,
            @Value("${cors.allowed-methods}") List<String> allowedMethods,
            @Value("${cors.allowed-headers}") List<String> allowedHeaders,
            @Value("${cors.allow-credentials:false}") boolean allowCredentials,
            @Value("${cors.max-age:3600}") long maxAge) {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(allowedOrigins);
        config.setAllowedMethods(allowedMethods);
        config.setAllowedHeaders(allowedHeaders);
        config.setAllowCredentials(allowCredentials);
        config.setMaxAge(maxAge);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
