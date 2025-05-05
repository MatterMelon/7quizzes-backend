package it.sevenbits.sevenquizzes.core.service.login;

import it.sevenbits.sevenquizzes.core.model.User;
import it.sevenbits.sevenquizzes.web.model.Login;
import it.sevenbits.sevenquizzes.web.model.RegistrationBody;

public interface ILoginService {
    User login(Login login);
    void createUser(RegistrationBody registrationBody);
}
