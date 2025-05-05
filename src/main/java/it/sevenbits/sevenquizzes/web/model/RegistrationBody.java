package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jetbrains.annotations.NotNull;

/**
 * Model for registration data
 */
public class RegistrationBody {
    private final String email;
    private final String name;
    private final String password;

    /**
     * Default constructor
     * @param email user email
     * @param name user name
     * @param password user password
     */
    @JsonCreator
    public RegistrationBody(
            @JsonProperty @NotNull final String email,
            @JsonProperty @NotNull final String name,
            @JsonProperty @NotNull final String password
    ) {
        this.email = email;
        this.name = name;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }
}
