package it.sevenbits.sevenquizzes.core.service.question;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;

/**
 * Question service interface
 */
public class QuestionService implements IQuestionService {
    private final IQuestionRepository questionRepository;
    private final IGameRepository gameRepository;

    /**
     * Default constructor
     * @param questionRepository question repository bean
     * @param gameRepository game repository bean
     */
    public QuestionService(final IQuestionRepository questionRepository, final IGameRepository gameRepository) {
        this.questionRepository = questionRepository;
        this.gameRepository = gameRepository;
    }

    @Override
    public Question getQuestionById(final String id) {
        return questionRepository.getQuestionById(id);
    }

    @Override
    public void answer(final String questionId, final String answerId) {
        Question question = questionRepository.getQuestionById(questionId);
        String correctAnswerId = question.getCorrectAnswerId();
        if (correctAnswerId.equals(answerId)) {

            // Берем пока что единстенную игру
            Game game = gameRepository.getGames().get(0);

            game.addScore(question.getScore());
        }
    }

    @Override
    public String getNextQuestionId(final String currentQuestionId) {
        return questionRepository.getNextQuestionId(currentQuestionId);
    }
}
