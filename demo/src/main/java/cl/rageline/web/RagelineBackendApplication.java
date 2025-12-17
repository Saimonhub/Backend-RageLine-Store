package cl.rageline.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication(scanBasePackages = "cl.rageline.web")
public class RagelineBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(RagelineBackendApplication.class, args);
        System.out.println("🚀 SERVIDOR INICIADO EN EL PUERTO 8090 🚀");
    }

    // ==========================================
    // SEGURIDAD: DEJAR PASAR TODO (Permite Login y H2)
    // ==========================================
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Apagar CSRF (Vital para POST login)
            .headers(headers -> headers.frameOptions(frame -> frame.disable())) // Permitir H2 Console
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/**").permitAll() // ¡DEJAR PASAR TODO!
            );
        return http.build();
    }

    // ==========================================
    // CORS: Permitir que React (puerto 3000) hable con Java (puerto 8090)
    // ==========================================
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        // Lista de puertos permitidos (React suele usar 3000)
        config.setAllowedOrigins(Arrays.asList("http://localhost:3000", "http://127.0.0.1:3000"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowedMethods(List.of("*"));
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}