package it.sevenbits.sevenquizzes.core.service.game;

import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;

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
    public String start() {
        Question firstQuestion = questionRepository.getFirstQuestion();
        return firstQuestion.getQuestionId();
    }
}
