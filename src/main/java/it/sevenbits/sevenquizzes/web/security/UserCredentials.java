package it.sevenbits.sevenquizzes.web.security;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class UserCredentials implements IUserCredentials {
    private final String username;
    private final Set<String> roles;

    @JsonCreator
    public UserCredentials(
            @JsonProperty final String username,
            @JsonProperty final Collection<String> roles
    ) {
        this.username = username;
        this.roles = Collections.unmodifiableSet(new LinkedHashSet<>(roles));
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
