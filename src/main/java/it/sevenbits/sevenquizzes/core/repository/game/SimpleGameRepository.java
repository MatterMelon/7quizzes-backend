package it.sevenbits.sevenquizzes.core.repository.game;

import it.sevenbits.sevenquizzes.core.model.Game;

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
        Game game = new Game(id);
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
}
