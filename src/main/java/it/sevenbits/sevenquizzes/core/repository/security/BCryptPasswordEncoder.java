package it.sevenbits.sevenquizzes.core.repository.security;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Password encoder realization
 */
public class BCryptPasswordEncoder implements IPasswordEncoder {
    private final int logRound = 10;

    /**
     * Checks if passwords are matching
     * @param plainPassword the entered plain text password
     * @param hashedPassword the stored hashed password
     * @return true if match
     */
    public boolean matches(final String plainPassword, final String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }

    @Override
    public String encode(final String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(logRound));
    }

}
