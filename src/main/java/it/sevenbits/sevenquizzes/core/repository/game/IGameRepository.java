package it.sevenbits.sevenquizzes.core.repository.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.Question;

import java.util.List;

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
     * Changes game's score
     * @param score score
     * @param gameId game id
     */
    void changeGameScore(String gameId, int score);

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
}
