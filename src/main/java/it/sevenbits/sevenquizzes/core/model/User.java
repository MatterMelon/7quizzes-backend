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
    private final String id;
    @JsonProperty
    private final String username;
    @JsonProperty
    private final String email;
    @JsonProperty
    private final List<String> roles;
    @JsonIgnore
    private final String password;

    /**
     * Default constructor
     * @param id user id
     * @param username username
     * @param email email
     * @param roles user roles
     * @param password password
     */
    public User(final String id, final String username, final String email, final List<String> roles, final String password) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.roles = roles;
        this.password = password;
    }

    /**
     * Constructor for JSON
     * @param id user id
     * @param username username
     * @param email email
     * @param roles user roles
     */
    @JsonCreator
    public User(final String id, final String username, final String email, final List<String> roles) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = null;
        this.roles = roles;
    }

    @JsonIgnore
    public String getUserId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getRoles() {
        return roles;
    }

    public String getPassword() {
        return password;
    }
}
