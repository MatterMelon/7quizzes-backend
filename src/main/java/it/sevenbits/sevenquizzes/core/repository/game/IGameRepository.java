package it.sevenbits.sevenquizzes.core.repository.game;

import it.sevenbits.sevenquizzes.core.model.Game;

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
     * Changes game's score
     * @param score score
     * @param gameId game id
     */
    void changeGameScore(String gameId, int score);
}
