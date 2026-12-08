package handbook.catalog;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.DefaultOAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.server.resource.introspection.BadOpaqueTokenException;
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
class LocalSecurity {
    @Bean
    SecurityFilterChain api(HttpSecurity http, OpaqueTokenIntrospector tokens) throws Exception {
        return http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(routes -> routes
                        .requestMatchers(HttpMethod.GET, "/api/items", "/api/items/*", "/actuator/health/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/items", "/api/items/*/reservations").hasAuthority("catalog:write")
                        .anyRequest().denyAll())
                .oauth2ResourceServer(resource -> resource.opaqueToken(opaque -> opaque.introspector(tokens)))
                .build();
    }

    @Bean
    OpaqueTokenIntrospector tokens(@Value("${CATALOG_WRITE_TOKEN:}") String configured) {
        byte[] expected = configured.getBytes(StandardCharsets.UTF_8);
        return presented -> {
            if (expected.length < 32 || !MessageDigest.isEqual(expected, presented.getBytes(StandardCharsets.UTF_8))) {
                throw new BadOpaqueTokenException("invalid token");
            }
            return new DefaultOAuth2AuthenticatedPrincipal("local-catalog-writer",
                    Map.of("sub", "local-catalog-writer"), List.of(new SimpleGrantedAuthority("catalog:write")));
        };
    }
}
