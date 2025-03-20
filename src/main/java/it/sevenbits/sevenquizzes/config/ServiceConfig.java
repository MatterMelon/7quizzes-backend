package it.sevenbits.sevenquizzes.config;

import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.core.service.game.GameService;
import it.sevenbits.sevenquizzes.core.service.game.IGameService;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import it.sevenbits.sevenquizzes.core.service.question.QuestionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Service config
 */
@Configuration
public class ServiceConfig {
    /**
     *  question service bean
     * @param questionRepository question repo bean
     * @param gameRepository game repo bean
     * @return question service bean
     */
    @Bean
    public IQuestionService questionService(final IQuestionRepository questionRepository, final IGameRepository gameRepository) {
        return new QuestionService(questionRepository, gameRepository);
    }

    /**
     * game service bean
     * @param questionRepository question repo bean
     * @return game service bean
     */
    @Bean
    public IGameService gameService(final IQuestionRepository questionRepository) {
        return new GameService(questionRepository);
    }
}
