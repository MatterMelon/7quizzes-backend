package it.sevenbits.sevenquizzes.core.repository.user;

import it.sevenbits.sevenquizzes.core.model.User;
import it.sevenbits.sevenquizzes.web.model.RegistrationBody;

import java.util.List;

public interface IDatabaseUserRepository {
    User findUserById(String id);
    User findUserByEmail(String email);
    List<User> findAll();
    User createUser(String username, String password, String email);
    void assignRole(String id ,String role);

}
