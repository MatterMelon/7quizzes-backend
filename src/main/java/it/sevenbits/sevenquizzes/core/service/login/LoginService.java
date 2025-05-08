package it.sevenbits.sevenquizzes.core.service.login;

import it.sevenbits.sevenquizzes.core.model.User;
import it.sevenbits.sevenquizzes.core.repository.security.IPasswordEncoder;
import it.sevenbits.sevenquizzes.core.repository.user.IDatabaseUserRepository;
import it.sevenbits.sevenquizzes.exception.LoginFailedException;
import it.sevenbits.sevenquizzes.exception.SignUpFailedException;
import it.sevenbits.sevenquizzes.web.model.Login;
import it.sevenbits.sevenquizzes.web.model.RegistrationBody;

/**
 * Login service handles login logic
 */
public class LoginService implements ILoginService {
    private final IDatabaseUserRepository userRepository;
    private final IPasswordEncoder passwordEncoder;

    /**
     * Default constructor
     * @param userRepository user repo bean
     * @param passwordEncoder password encoder
     */
    public LoginService(
           final IDatabaseUserRepository userRepository,
           final IPasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User login(final Login login) {
        User user = userRepository.findUserByEmail(login.getLogin());

        if (user == null) {
            throw new LoginFailedException("User " +  login.getLogin() + " not found.");
        }

        if (!passwordEncoder.matches(login.getPassword(), user.getPassword())) {
            throw new LoginFailedException("Wrong password.");
        }

        return new User(user.getUserId(), user.getEmail(),  user.getUsername(), user.getRoles());
    }

    @Override
    public void createUser(final RegistrationBody registrationBody) {
        if (userRepository.findUserByEmail(registrationBody.getEmail()) != null) {
            throw new SignUpFailedException("User with this email already exists");
        }

        String passwordHash = passwordEncoder.encode(registrationBody.getPassword());
        String role = "USER";

        User newUser = userRepository.createUser(registrationBody.getName(), passwordHash, registrationBody.getEmail());
        userRepository.assignRole(newUser.getUserId(), role);
    }
}
