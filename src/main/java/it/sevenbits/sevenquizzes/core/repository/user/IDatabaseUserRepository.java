package it.sevenbits.sevenquizzes.core.repository.user;

import it.sevenbits.sevenquizzes.core.model.User;

import java.util.List;

/**
 * User repo interface
 */
public interface IDatabaseUserRepository {
    /**
     * Finds a user by its id
     * @param id user id
     * @return user
     */
    User findUserById(String id);

    /**
     * Finds a user by its email
     * @param email user's email
     * @return user
     */
    User findUserByEmail(String email);

    /**
     * Finds all the users in db
     * @return users list
     */
    List<User> findAll();

    /**
     * Creates a new user in db
     * @param username new user's name
     * @param password new user's password
     * @param email new user's email
     * @return created user
     */
    User createUser(String username, String password, String email);

    /**
     * Assigns a new role to the user
     * @param id user id
     * @param role new role
     */
    void assignRole(String id, String role);

}
