package it.sevenbits.sevenquizzes.web.security;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AuthRoleRequired {
    /**
     * value
     * @return value
     */
    String value();
}

