package it.sevenbits.sevenquizzes.core.service.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.GameInfo;
import it.sevenbits.sevenquizzes.web.model.PlayerScoreInfo;

import java.sql.SQLException;
import java.time.Instant;
import java.util.List;

/**
 * Game service
 */
public interface IGameService {
    /**
     * Starts a new game
     * @param roomId room id
     * @param playerId player id
     * @param questionCount question count
     * @return id of the first question
     * @throws SQLException e
     */
    String start(String roomId, String playerId, int questionCount) throws SQLException;

    /**
     * Gets a game by its room id
     * @param roomId room id
     * @return game
     */
    Game getGameByRoomId(String roomId);

    /**
     * Gets info about a game in a specific room
     * @param roomId game's room
     * @throws SQLException exception
     * @return GameInfoResponse
     */
    GameInfo getGameInfo(String roomId) throws SQLException;

    /**
     * Gets game rules
     * @return rules text
     */
    String getRules();

    /**
     * Gets information about players score for a certain game
     * @param gameId game id
     * @return score info
     */
    List<PlayerScoreInfo> getPlayersScore(String gameId);

    /**
     * Gets current question for a player in a game
     * @param gameId game id
     * @param playerId player id
     * @return current question
     */
    String getCurrentQuestionIdForPlayer(String gameId, String playerId);

    /**
     * Gets a number of the question in the given game
     * @param gameId game id
     * @param questionId question id
     * @return question number in the game
     */
    int getGameQuestionNumber(String gameId, String questionId);

    /**
     * Schedule a game end
     * @param gameId game id
     * @param endTime end time
     */
    void scheduleGameEnd(String gameId, Instant endTime);

    /**
     * Cancel scheduled game end
     * @param gameId game id
     */
    void cancelScheduledGameEnd(String gameId);

    /**
     * gets running game by room id
     * @param roomId room id
     * @return game
     */
    Game getRunningGameByRoomId(String roomId);
}
