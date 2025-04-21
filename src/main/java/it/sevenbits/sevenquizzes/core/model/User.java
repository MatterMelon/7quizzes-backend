package it.sevenbits.sevenquizzes.core.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * User model
 */
public class User {
    @JsonProperty
    private final String username;
    @JsonProperty
    private final List<String> roles;
    @JsonIgnore
    private final String password;

    /**
     * Default constructor
     * @param username username
     * @param roles user roles
     * @param password password
     */
    @JsonCreator
    public User(final String username, final List<String> roles, final String password) {
        this.username = username;
        this.roles = roles;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public String getPassword() {
        return password;
    }
}
