package it.sevenbits.sevenquizzes.web.security;

import it.sevenbits.sevenquizzes.core.model.User;

/**
 * Jwt token service interface
 */
public interface IJwtTokenService {
    /**
     * Parses the token
     * @param token the token string to parse
     * @return authenticated data
     */
    IUserCredentials parseToken(String token);

    /**
     * Creates new Token for user.
     * @param user contains User to be represented as token
     * @return signed token
     */
    String createToken(User user);
}
