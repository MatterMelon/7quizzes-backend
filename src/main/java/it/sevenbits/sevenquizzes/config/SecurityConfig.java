package it.sevenbits.sevenquizzes.config;

import it.sevenbits.sevenquizzes.core.repository.security.BCryptPasswordEncoder;
import it.sevenbits.sevenquizzes.core.repository.security.IPasswordEncoder;
import it.sevenbits.sevenquizzes.web.security.IJwtTokenService;
import it.sevenbits.sevenquizzes.web.security.JsonWebTokenService;
import it.sevenbits.sevenquizzes.web.security.JwtSettings;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {
    @Bean
    public IPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean("jwtTokenService")
    public IJwtTokenService jwtTokenService(final JwtSettings settings) {
        return new JsonWebTokenService(settings);
    }
}
