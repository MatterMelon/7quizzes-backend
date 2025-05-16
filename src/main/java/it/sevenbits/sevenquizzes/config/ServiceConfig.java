package it.sevenbits.sevenquizzes.config;

import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.core.repository.room.IRoomRepository;
import it.sevenbits.sevenquizzes.core.repository.security.IPasswordEncoder;
import it.sevenbits.sevenquizzes.core.repository.user.IDatabaseUserRepository;
import it.sevenbits.sevenquizzes.core.service.game.GameService;
import it.sevenbits.sevenquizzes.core.service.game.IGameService;
import it.sevenbits.sevenquizzes.core.service.login.ILoginService;
import it.sevenbits.sevenquizzes.core.service.login.LoginService;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import it.sevenbits.sevenquizzes.core.service.question.QuestionService;
import it.sevenbits.sevenquizzes.core.service.room.IRoomService;
import it.sevenbits.sevenquizzes.core.service.room.RoomService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.TaskScheduler;

/**
 * Service config
 */
@Configuration
public class ServiceConfig {
    /**
     *  question service bean
     * @param questionRepository question repo bean
     * @param gameRepository game repo bean
     * @param roomRepository room repo bean
     * @return question service bean
     */
    @Bean
    public IQuestionService questionService(
            final IQuestionRepository questionRepository,
            final IGameRepository gameRepository,
            final IRoomRepository roomRepository) {
        return new QuestionService(questionRepository, gameRepository, roomRepository);
    }

    /**
     * game service bean
     * @param questionRepository question repo bean
     * @param roomRepository room repo bean
     * @param gameRepository game repo bean
     * @param questionService question service bean
     * @param userRepository user repo bean
     * @param taskScheduler task scheduler bean
     * @return game service bean
     */
    @Bean
    public IGameService gameService(
            final IGameRepository gameRepository,
            final IRoomRepository roomRepository,
            final IQuestionRepository questionRepository,
            final IQuestionService questionService,
            final IDatabaseUserRepository userRepository,
            final TaskScheduler taskScheduler
    ) {
        return new GameService(
                gameRepository,
                roomRepository,
                questionRepository,
                questionService,
                userRepository,
                taskScheduler
        );
    }

    /**
     * room service
     * @param roomRepository room repo
     * @return room service bean
     */
    @Bean
    public IRoomService roomService(final IRoomRepository roomRepository) {
        return new RoomService(roomRepository);
    }

    /**
     * Login service bean
     * @param userRepository user repo bean
     * @param passwordEncoder password encoder
     * @return login service
     */
    @Bean
    public ILoginService loginService(
            final IDatabaseUserRepository userRepository,
            final IPasswordEncoder passwordEncoder
    ) {
        return new LoginService(userRepository, passwordEncoder);
    }
}
