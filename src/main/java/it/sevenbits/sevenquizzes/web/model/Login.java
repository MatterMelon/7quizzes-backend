package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Login model
 */
public class Login {
    private final String login;
    private final String password;

    /**
     * Default constructor
     * @param login login
     * @param password password
     */
    @JsonCreator
    public Login(
            @JsonProperty("login") final String login,
            @JsonProperty("password") final String password) {
        this.login = login;
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

}
