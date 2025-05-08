package it.sevenbits.sevenquizzes.core.repository.security;

/**
 * Password encoder
 */
public interface IPasswordEncoder {
    /**
     * Checks the entered password matches with the hashed password
     * @param plainPassword the entered plain text password
     * @param hashedPassword the stored hashed password
     * @return true if the password matches with the hash
     */
    boolean matches(String plainPassword, String hashedPassword);

    /**
     * Encodes a password
     * @param plainPassword plain password
     * @return encoded password
     */
    String encode(String plainPassword);

}
