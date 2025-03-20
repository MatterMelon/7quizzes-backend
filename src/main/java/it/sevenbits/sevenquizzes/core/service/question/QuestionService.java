package it.sevenbits.sevenquizzes.core.service.question;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.web.model.AnswerResponse;

import java.sql.SQLException;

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
    public Question getQuestionById(final String id) throws Exception {
        return questionRepository.getQuestionById(id);
    }

    @Override
    public AnswerResponse answer(final String questionId, final String answerId) throws Exception {
        Question question = questionRepository.getQuestionById(questionId);
        String correctAnswerId = question.getCorrectAnswerId();
        Game game = gameRepository.getGames().get(0);
        int totalScore = game.getTotalScore();

        if (correctAnswerId.equals(answerId)) {
            int newScore = game.getTotalScore() + question.getScore();
            gameRepository.changeGameScore(game.getId(), newScore);
            totalScore = newScore;
        }

        return new AnswerResponse(
                question.getCorrectAnswerId(),
                getNextQuestionId(questionId),
                totalScore,
                question.getScore()
        );
    }

    @Override
    public String getNextQuestionId(final String currentQuestionId) throws SQLException {
        return questionRepository.getNextQuestionId(currentQuestionId);
    }
}
