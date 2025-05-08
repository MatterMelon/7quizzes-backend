package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.model.User;
import it.sevenbits.sevenquizzes.core.repository.user.IDatabaseUserRepository;
import it.sevenbits.sevenquizzes.web.model.WhoAmIResponse;
import it.sevenbits.sevenquizzes.web.security.AuthRoleRequired;
import it.sevenbits.sevenquizzes.web.security.IUserCredentials;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

/**
 * User repository
 */
@RestController
public class UserController {
    private final IDatabaseUserRepository userRepositroy;

    /**
     * Default constructor
     * @param userRepository user repository bean
     */
    public UserController(final IDatabaseUserRepository userRepository) {
        this.userRepositroy = userRepository;
    }

    /**
     * Get all users request
     * @return users list
     */
    @GetMapping(value = "/users")
    @AuthRoleRequired("ADMIN")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepositroy.findAll());
    }

    /**
     * Get user by id request
     * @param id user id
     * @return user
     */
    @GetMapping(value = "/users/{id}")
    @AuthRoleRequired("ADMIN")
    public ResponseEntity<User> getUserInfo(@PathVariable final String id) {
        return Optional
                .ofNullable(userRepositroy.findUserById(id))
                .map(user -> ResponseEntity.ok().body(user))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Returns information about the user and his role
     * @param userCredentials user credentials
     * @return user credentials info
     */
    @GetMapping(path = "/whoami")
    @AuthRoleRequired("USER")
    public ResponseEntity<WhoAmIResponse> get(
           final IUserCredentials userCredentials
    ) {
        return ResponseEntity.ok(new WhoAmIResponse(userCredentials.getId(), userCredentials.getUsername(), userCredentials.getRoles()));
    }

}
