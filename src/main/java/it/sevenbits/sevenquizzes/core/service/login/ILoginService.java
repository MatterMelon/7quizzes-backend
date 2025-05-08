package it.sevenbits.sevenquizzes.core.service.login;

import it.sevenbits.sevenquizzes.core.model.User;
import it.sevenbits.sevenquizzes.web.model.Login;
import it.sevenbits.sevenquizzes.web.model.RegistrationBody;

/**
 * Login service interface
 */
public interface ILoginService {
    /**
     * Login operation
     * @param login login data
     * @return user model
     */
    User login(Login login);

    /**
     * Creates a new user in a db
     * @param registrationBody new user info model
     */
    void createUser(RegistrationBody registrationBody);
}
