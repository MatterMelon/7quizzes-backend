package it.sevenbits.sevenquizzes.core.repository.user;

import it.sevenbits.sevenquizzes.core.model.User;

import java.util.List;

public interface IDatabaseUserRepository {
    User findUserById(String id);
    User findUserByEmail(String email);
    List<User> findAll();
}
