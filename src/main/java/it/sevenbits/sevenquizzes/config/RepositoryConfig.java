package it.sevenbits.sevenquizzes.config;

import it.sevenbits.sevenquizzes.core.repository.answer.DatabaseAnswerRepository;
import it.sevenbits.sevenquizzes.core.repository.answer.IAnswerRepository;
import it.sevenbits.sevenquizzes.core.repository.answer.SimpleAnswerRepository;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.game.SimpleGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.DatabaseQuestionRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.core.repository.question.SimpleQuestionRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Repository config
 */
@Configuration
public class RepositoryConfig {

    /**
     * answer repo bean
     * @return answer repo bean
     */
    @Bean
    public IAnswerRepository answerRepository() {
        return new DatabaseAnswerRepository();
    }

    /**
     * question repo bean
     * @param answerRepository answer repo bean
     * @return question repo bean
     */
    @Bean
    public IQuestionRepository questionRepository(final IAnswerRepository answerRepository) throws Exception {
        return new DatabaseQuestionRepository();
    }

    /**
     * game repo bean
     * @return game repo bean
     */
    @Bean
    public IGameRepository gameRepository() {
        return new SimpleGameRepository();
    }
}
