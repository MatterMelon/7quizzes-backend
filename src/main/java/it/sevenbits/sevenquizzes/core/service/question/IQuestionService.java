package it.sevenbits.sevenquizzes.core.service.question;

import it.sevenbits.sevenquizzes.core.model.Question;

import java.sql.SQLException;

/**
 * Question service interface
 */
public interface IQuestionService {
    /**
     * Returns a question by its id
     * @param id question id
     * @return question
     */
    Question getQuestionById(String id) throws Exception;

    /**
     * Answer a question. Checks if the answer is correct and if so, adds score to the game
     * @param questionId id of the question
     * @param answerId answer id
     */
    void answer(String questionId, String answerId) throws Exception;

    /**
     * Returns an id of the next question
      * @param currentQuestionId id of the current question
     * @return next question id
     */
    String getNextQuestionId(String currentQuestionId) throws SQLException;
}
