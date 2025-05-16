package it.sevenbits.sevenquizzes.core.repository.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.Question;

import java.util.List;
import java.util.Map;

/**
 * Game repository
 */
public interface IGameRepository {
    /**
     * Return a list of existing games
     * @return list of all games
     */
    List<Game> getGames();

    /**
     * Returns a game by its id
     * @param id game id
     * @return game
     */
    Game getGameById(String id);

    /**
     * Returns a game by its room id
     * @param id room id
     * @return game
     */
    Game getGameByRoomId(String id);

    /**
     * Changes player's score in the current game
     * @param gameId game id
     * @param playerId player id
     * @param score score
     */
    void changePlayerScore(String gameId, String playerId, int score);

    /**
     * Changes a game status
     * @param gameId game id
     * @param status new game status
     */
    void changeGameStatus(String gameId, String status);

    /**
     * Delete the game
     * @param gameId game id
     */
    void deleteGame(String gameId);

    /**
     * Create a game
     * @param roomId room id for a game
     * @param questionCount amount of questions for the game
     * @return game
     */
    Game createGame(String roomId, int questionCount);

    /**
     * Fills a game with question
     * @param gameId game id
     * @param questions questions
     */
    void fillGameWithQuestions(String gameId, List<Question> questions);

    /**
     * Gets game rules
     * @return rules text
     */
    String getRules();

    /**
     * Gets player id and score for a game
     * @param gameId game id
     * @return map with player id and his score
     */
    Map<String, Integer> getPlayerScores(String gameId);

    /**
     * Gets score for a single player by game and player ids
     * @param gameId game id
     * @param playerId player id
     * @return player score
     */
    int getPlayerScore(String gameId, String playerId);

    /**
     * Gets an id for a current question for the player in the game
     * @param gameId game id
     * @param playerId player id
     * @return question id
     */
    String getCurrentQuestionForPlayer(String gameId, String playerId);

    /**
     * Gets a number of the question in the given game
     * @param gameId game id
     * @param questionId question id
     * @return question number in the game
     */
    int getGameQuestionNumber(String gameId, String questionId);

    /**
     * Joins a player to the game
     * @param gameId game id
     * @param playerIds player ids
     * @param firstQuestionId id of the first question for the player
     */
    void joinPlayersToTheGame(String gameId, List<String> playerIds, String firstQuestionId);

    /**
     * Changes the current question for a player
     * @param gameId game id
     * @param playerId player id
     * @param newQuestionId new question id
     */
    void changeCurrentQuestion(String gameId, String playerId, String newQuestionId);

    /**
     * Gets ruuning game by room id
     * @param roomId room id
     * @return Running game or null if it doesn't exist
     */
    Game getRunningGameByRoomId(String roomId);

    /**
     * Checks if all players in the game answered their questions
     * @param gameId game id
     * @return true if they've answered
     */
    boolean haveAllPlayersAnswered(String gameId);
}
