package it.sevenbits.sevenquizzes.core.repository.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import org.springframework.jdbc.core.JdbcOperations;

import java.util.List;

/**
 * Database implementation of the game repo
 */
public class DatabaseGameRepository implements IGameRepository {
    private JdbcOperations jdbcOperations;

    /**
     * Default constructor
     * @param jdbcOperations jdbcOperations
     */
    public DatabaseGameRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public List<Game> getGames() {
        return jdbcOperations.query(
                "SELECT * from game",
                (resultSet, i) -> {
                    String id = resultSet.getString(1);
                    int totalScore = resultSet.getInt(2);
                    return new Game(id, totalScore);
                });
    }

    @Override
    public Game getGameById(final String id) {
        return jdbcOperations.queryForObject(
                "SELECT * from game WHERE id = ?",
                (resultSet, i) -> {
                    String gameId = resultSet.getString("id");
                    int totalScore = resultSet.getInt("total_score");
                    return new Game(gameId, totalScore);
                }, id);
    }

    @Override
    public void changeGameScore(final String gameId, final int score) {
       jdbcOperations.update(
                "UPDATE game SET total_score = ? WHERE id = ?",
                score, gameId
        );
    }
}