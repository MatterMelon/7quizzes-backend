package it.sevenbits.sevenquizzes.core.repository.security;

import org.mindrot.jbcrypt.BCrypt;

public class BCryptPasswordEncoder implements IPasswordEncoder {
    public boolean matches(final String plainPassword, final String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }

    @Override
    public String encode(final String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(10));
    }

}
