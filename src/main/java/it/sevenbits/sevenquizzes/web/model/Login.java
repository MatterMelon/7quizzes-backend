package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Login model
 */
public class Login {
    private final String email;
    private final String password;

    /**
     * Default constructor
     * @param email email
     * @param password password
     */
    @JsonCreator
    public Login(
            @JsonProperty("email") final String email,
            @JsonProperty("password") final String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

}
