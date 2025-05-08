package it.sevenbits.sevenquizzes.core.repository.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.Question;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Simple realisation of the game repositroy
 */
public class SimpleGameRepository implements IGameRepository {
    private final Map<String, Game> games = new HashMap<>();

    /**
     * Default constructor
     */
    public SimpleGameRepository() {
        String id = getNextId();
        Game game = new Game(id, "", "", 0, "");
        games.put(id, game);
    }

    private String getNextId() {
        return UUID.randomUUID().toString();
    }

    @Override
    public List<Game> getGames() {
        return new ArrayList<>(games.values());
    }

    @Override
    public Game getGameById(final String id) {
        return games.get(id);
    }

    @Override
    public Game getGameByRoomId(final String id) {
        return null;
    }

    @Override
    public void changeGameScore(final String gameId, final int score) {
        Game game = games.get(gameId);
        game.addScore(score);
    }

    @Override
    public void changeGameStatus(final String gameId, final String status) {

    }

    @Override
    public void deleteGame(final String gameId) {

    }

    @Override
    public Game createGame(final String roomId, final String playerId) {
        return null;
    }

    @Override
    public void fillGameWithQuestions(final String gameId, final List<Question> questions) {

    }

    @Override
    public String getRules() {
        return "";
    }
}
