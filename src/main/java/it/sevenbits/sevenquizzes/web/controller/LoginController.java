package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.model.User;
import it.sevenbits.sevenquizzes.core.service.login.ILoginService;
import it.sevenbits.sevenquizzes.exception.SignUpFailedException;
import it.sevenbits.sevenquizzes.web.model.Login;
import it.sevenbits.sevenquizzes.web.model.RegistrationBody;
import it.sevenbits.sevenquizzes.web.model.Token;
import it.sevenbits.sevenquizzes.web.security.IJwtTokenService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Handles login and registration endpoints
 */
@RestController
public class LoginController {
    private final IJwtTokenService jwtTokenService;
    private final ILoginService loginService;

    /**
     * Default constructor
     * @param jwtTokenService jwt service
     * @param loginService login service
     */
    public LoginController(
            @Qualifier("jwtTokenService")
            final IJwtTokenService jwtTokenService,
            final  ILoginService loginService
    ) {
        this.jwtTokenService = jwtTokenService;
        this.loginService = loginService;
    }

    /**
     * Sign in
     * @param login login data
     * @return access token
     */
    @PostMapping(value = "/signin")
    public Token create(@RequestBody final Login login) {
        User user = loginService.login(login);
        String token = jwtTokenService.createToken(user);
        return new Token(token);
    }

    /**
     * Register a new user in the system
     * @param registrationBody registration data
     * @return void
     */
    @PostMapping(value = "/signup")
    public ResponseEntity<Void> register(@RequestBody final RegistrationBody registrationBody) {
        try {
            loginService.createUser(registrationBody);
            return ResponseEntity.ok().build();
        } catch (SignUpFailedException e) {
            return ResponseEntity.badRequest().build();
        }
    }

}
