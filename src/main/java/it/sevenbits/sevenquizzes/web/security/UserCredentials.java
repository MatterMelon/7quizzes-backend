package it.sevenbits.sevenquizzes.web.security;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * User credentials model
 */
public class UserCredentials implements IUserCredentials {
    private final String id;
    private final String username;
    private final Set<String> roles;

    /**
     * Default constructor
     * @param id user id
     * @param username user name
     * @param roles user roles
     */
    @JsonCreator
    public UserCredentials(
            @JsonProperty final String id,
            @JsonProperty final String username,
            @JsonProperty final Collection<String> roles
    ) {
        this.id = id;
        this.username = username;
        this.roles = Collections.unmodifiableSet(new LinkedHashSet<>(roles));
    }
    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public Set<String> getRoles() {
        return this.roles;
    }
}
