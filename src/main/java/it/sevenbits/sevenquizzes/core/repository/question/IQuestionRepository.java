package it.sevenbits.sevenquizzes.core.repository.question;

import it.sevenbits.sevenquizzes.core.model.Question;

import java.sql.SQLException;

/**
 * Question repositroy
 */
public interface IQuestionRepository {
    /**
     * Returns a question by its id
     * @param id question id
     * @return question
     * @throws Exception e
     */
    Question getQuestionById(String id) throws Exception;

    /**
     * Returns the first question from the repository
     * @return first question
     * @throws SQLException e
     */
    Question getFirstQuestion() throws SQLException;

    /**
     * Returns an id of the next question
     * @param currentQuestionId id of the current question
     * @return next question id
     * @throws SQLException e
     */
    String getNextQuestionId(String currentQuestionId) throws SQLException;
}
