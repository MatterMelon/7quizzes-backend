package it.sevenbits.sevenquizzes.core.service.login;

import it.sevenbits.sevenquizzes.core.model.User;
import it.sevenbits.sevenquizzes.web.model.Login;

public interface ILoginService {
    User login(Login login);
}
