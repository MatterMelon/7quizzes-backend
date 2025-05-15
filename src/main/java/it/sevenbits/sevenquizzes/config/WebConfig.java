package it.sevenbits.sevenquizzes.config;

import it.sevenbits.sevenquizzes.web.security.IJwtTokenService;
import it.sevenbits.sevenquizzes.web.security.JwtAuthInterceptor;
import it.sevenbits.sevenquizzes.web.security.UserCredentialsResolver;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

/**
 * Web configuration
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final IJwtTokenService jwtTokenService;

    /**
     * Default constructor
     * @param jwtTokenService jwtTokenService
     */
    public WebConfig(final IJwtTokenService jwtTokenService) {
        this.jwtTokenService = jwtTokenService;
    }

    @Override
    public void addArgumentResolvers(final List<HandlerMethodArgumentResolver> argumentResolvers) {
        argumentResolvers.add(new UserCredentialsResolver());
    }

    @Override
    public void addInterceptors(final InterceptorRegistry registry) {
        registry.addInterceptor(
                new JwtAuthInterceptor(jwtTokenService)
        );
    }

}
