package it.sevenbits.sevenquizzes.web.security;

import java.util.Set;

/**
 * User credentials
 */
public interface IUserCredentials {
    /**
     * Get username
     * @return username
     */
    String getUsername();

    /**
     * get user roles
     * @return user roles
     */
    Set<String> getRoles();
}
