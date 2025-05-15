package it.sevenbits.sevenquizzes.core.service.question;

import it.sevenbits.sevenquizzes.core.model.AnswerInfo;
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
     * @throws Exception e
     */
    Question getQuestionById(String id) throws Exception;

    /**
     * Answer a question for a player.
     * Checks if question is the actual question for the player.
     * Checks if  the answer is correct and if so, adds score to the game
     * @param roomId id of the room
     * @param playerId player id
     * @param questionId id of the question
     * @param answerId answer id
     * @throws Exception e
     * @return answer response object
     */
    AnswerInfo answer(String roomId, String playerId, String questionId, String answerId) throws Exception;

    /**
     * Returns an id of the next question
      * @param currentQuestionId id of the current question
     * @param gameId id of the game
     * @throws SQLException e
     * @return next question id
     */
    String getNextGameQuestionId(String gameId, String currentQuestionId) throws SQLException;

    /**
     * Gets a first question of the game
     * @param gameId game id
     * @return question
     * @throws SQLException exception
     */
    Question getFirstGameQuestion(String gameId) throws SQLException;

    /**
     * Return question of the game in the particular room by id
     * @param roomId room id
     * @param questionId question id
     * @throws Exception excrption
     * @return question model
     */
    Question getGameQuestionById(String roomId, String questionId) throws Exception;
}
