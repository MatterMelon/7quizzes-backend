package it.sevenbits.sevenquizzes.core.repository.user;

import it.sevenbits.sevenquizzes.core.model.User;

import java.util.List;

public interface IDatabaseUserRepositroy {
    User findUserByUsername(String username);
    List<User> findAll();
}
