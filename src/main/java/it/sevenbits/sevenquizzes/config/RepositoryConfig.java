package it.sevenbits.sevenquizzes.config;

import it.sevenbits.sevenquizzes.core.repository.answer.DatabaseAnswerRepository;
import it.sevenbits.sevenquizzes.core.repository.answer.IAnswerRepository;
import it.sevenbits.sevenquizzes.core.repository.game.DatabaseGameRepository;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.DatabaseQuestionRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.core.repository.room.DatabaseRoomRepository;
import it.sevenbits.sevenquizzes.core.repository.room.IRoomRepository;
import it.sevenbits.sevenquizzes.core.repository.user.DatabaseUserRepository;
import it.sevenbits.sevenquizzes.core.repository.user.IDatabaseUserRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcOperations;

/**
 * Repository config
 */
@Configuration
public class RepositoryConfig {

    /**
     * answer repo bean
     * @param jdbcOperations jdbcOperations
     * @return answer repo bean
     */
    @Bean
    public IAnswerRepository answerRepository(@Qualifier("jdbcOperations") final JdbcOperations jdbcOperations) {
        return new DatabaseAnswerRepository(jdbcOperations);
    }

    /**
     * question repo bean
     * @param answerRepository answer repo bean
     * @param jdbcOperations jdbcOperations
     * @return question repo bean
     */
    @Bean
    public IQuestionRepository questionRepository(
            @Qualifier("jdbcOperations") final JdbcOperations jdbcOperations,
            final IAnswerRepository answerRepository) {
        return new DatabaseQuestionRepository(jdbcOperations, answerRepository);
    }

    /**
     * game repo bean
     * @param jdbcOperations jdbcOperations
     * @return game repo bean
     */
    @Bean
    public IGameRepository gameRepository(@Qualifier("jdbcOperations") final JdbcOperations jdbcOperations) {
        return new DatabaseGameRepository(jdbcOperations);
    }

    /**
     * room repo
     * @param jdbcOperations jdbcOperations
     * @return room repo bean
     */
    @Bean
    public IRoomRepository roomRepository(@Qualifier("jdbcOperations") final JdbcOperations jdbcOperations) {
        return new DatabaseRoomRepository(jdbcOperations);
    }

    /**
     * User repository bean
      * @param jdbcOperations jdbcOperations
     * @return User repo bean
     */
    @Bean
    public IDatabaseUserRepository userRepository(@Qualifier("jdbcOperations") final JdbcOperations jdbcOperations) {
        return new DatabaseUserRepository(jdbcOperations);
    }
}
