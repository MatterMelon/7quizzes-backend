package it.sevenbits.sevenquizzes.core.repository.question;

import it.sevenbits.sevenquizzes.core.model.Question;

import java.sql.SQLException;
import java.util.List;

/**
 * Question repository
 */
public interface IQuestionRepository {
    /**
     * Gets a count of questions in the question table
     * @return question count
     */
    int getQuestionCount();

    /**
     * Picks random questions from question table
     * @param amount question amount to pick
     * @return questions list
     */
    List<Question> pickRandomQuestions(int amount);

    /**
     * Returns a question by its id
     * @param questionId question id
     * @return question
     * @throws Exception e
     */
    Question getQuestionById(String questionId) throws Exception;

    /**
     * Gets a question by its index in the table
     * @param number question index
     * @return question
     */
    Question getQuestionByNumber(int number);

    /**
     * Returns the first question from the repository
     * @param gameId game id
     * @return first question
     * @throws SQLException e
     */
    Question getFirstGameQuestion(String gameId) throws SQLException;

    /**
     * Returns an id of the next question
     * @param currentQuestionId id of the current question
     * @param gameId id of the game to operate with
     * @return next question id
     * @throws SQLException e
     */
    String getNextGameQuestionId(String gameId, String currentQuestionId) throws SQLException;

    /**
     * Returns list of questions for the game
     * @param gameId game id
     * @throws Exception exception
     * @return question list
     */
    List<Question> getQuestionsByGameId(String gameId) throws Exception;
}
