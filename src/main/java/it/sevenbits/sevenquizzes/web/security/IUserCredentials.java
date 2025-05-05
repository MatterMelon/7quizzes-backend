package it.sevenbits.sevenquizzes.web.security;

import java.util.Set;

/**
 * User credentials
 */
public interface IUserCredentials {
    /**
     * Get user id
     * @return id
     */
    String getId();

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
