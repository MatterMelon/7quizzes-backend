package it.sevenbits.sevenquizzes.core.service.game;

import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;

import java.sql.SQLException;

/**
 * Game service
 */
public class GameService implements IGameService {
    private final IQuestionRepository questionRepository;

    /**
     * Default constructor
     * @param questionRepository question repository bean
     */
    public GameService(final IQuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @Override
    public String start() throws SQLException {
        Question firstQuestion = questionRepository.getFirstQuestion();
        return firstQuestion.getQuestionId();
    }
}
