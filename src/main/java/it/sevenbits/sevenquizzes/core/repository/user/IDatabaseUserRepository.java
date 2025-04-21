package it.sevenbits.sevenquizzes.core.repository.user;

import it.sevenbits.sevenquizzes.core.model.User;

import java.util.List;

public interface IDatabaseUserRepository {
    User findUserByUsername(String username);
    List<User> findAll();
}
