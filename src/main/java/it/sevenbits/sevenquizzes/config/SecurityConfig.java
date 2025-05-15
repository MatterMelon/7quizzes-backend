package it.sevenbits.sevenquizzes.config;

import it.sevenbits.sevenquizzes.core.repository.security.BCryptPasswordEncoder;
import it.sevenbits.sevenquizzes.core.repository.security.IPasswordEncoder;
import it.sevenbits.sevenquizzes.web.security.IJwtTokenService;
import it.sevenbits.sevenquizzes.web.security.JsonWebTokenService;
import it.sevenbits.sevenquizzes.web.security.JwtSettings;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Securuty configuration
 */
@Configuration
public class SecurityConfig {
    /**
     * password encoder bean
     * @return password encoder
     */
    @Bean
    public IPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * JWT service bean
     * @param settings JWT Settings
     * @return JWT Service
     */
    @Bean("jwtTokenService")
    public IJwtTokenService jwtTokenService(final JwtSettings settings) {
        return new JsonWebTokenService(settings);
    }
}
