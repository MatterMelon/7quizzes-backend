package it.sevenbits.sevenquizzes.core.repository.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.GameStatus;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.exception.RoomNotFoundException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;

import java.util.List;
import java.util.UUID;

/**
 * Database implementation of the game repo
 */
public class DatabaseGameRepository implements IGameRepository {
    private JdbcOperations jdbcOperations;

    private String getNextId() {
        return UUID.randomUUID().toString();
    }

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
                    String id = resultSet.getString("id");
                    String roomId = resultSet.getString("room_id");
                    int questionCount = resultSet.getInt("question_count");
                    String status = resultSet.getString("status");
                    return new Game(id, roomId, questionCount, status);
                });
    }

    @Override
    public Game getGameById(final String id) {
        return jdbcOperations.queryForObject(
                "SELECT * from game WHERE id = ?",
                (resultSet, i) -> {
                    String gameId = resultSet.getString("id");
                    String roomId = resultSet.getString("room_id");
                    int questionCount = resultSet.getInt("question_count");
                    String status = resultSet.getString("status");
                    return new Game(gameId, roomId, questionCount, status);
                }, id);
    }

    @Override
    public Game getGameByRoomId(final String id) {
        try {
            return jdbcOperations.queryForObject(
                    "SELECT * from game WHERE room_id = ?",
                    (resultSet, i) -> {
                        String gameId = resultSet.getString("id");
                        String roomId = resultSet.getString("room_id");
                        int questionCount = resultSet.getInt("question_count");
                        String status = resultSet.getString("status");
                        return new Game(gameId, roomId, questionCount, status);
                    }, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void changeGameScore(final String gameId, final int score) {
       jdbcOperations.update(
                "UPDATE game SET total_score = ? WHERE id = ?",
                score, gameId
        );
    }

    @Override
    public void changeGameStatus(final String gameId, final String status) {
        jdbcOperations.update("UPDATE game SET status = ? WHERE id = ?",
                status, gameId
        );
    }

    @Override
    public void deleteGame(final String gameId) {
        jdbcOperations.update("DELETE FROM game WHERE id = ?", gameId);
    }

    @Override
    public Game createGame(final String roomId, final int questionCount) {
        String checkRoomSql = "SELECT 1 FROM room WHERE id = ?";
        boolean roomExists = !jdbcOperations.queryForList(checkRoomSql, roomId).isEmpty();

        if (!roomExists) {
            throw new RoomNotFoundException("Room with given id doesn't exist");
        }

        String gameId = getNextId();
        String sql = "INSERT INTO game (id, room_id, question_count, status) VALUES (?, ?, ?, ?)";

        jdbcOperations.update(sql, gameId, roomId, questionCount, GameStatus.READY_TO_START);

        return new Game(gameId, roomId, questionCount, GameStatus.READY_TO_START);
    }

    @Override
    public void fillGameWithQuestions(final String gameId, final List<Question> questions) {
        for (int i = 0; i < questions.size(); i++) {
            jdbcOperations.update(
                    "INSERT INTO game_question (game_id, question_id, question_number) VALUES (?, ?, ?)",
                    gameId,
                    questions.get(i).getQuestionId(),
                    i + 1
            );
        }
    }

    @Override
    public String getRules() {
        return jdbcOperations.queryForObject(
            "SELECT * FROM rules",
            (resultSet, i) -> resultSet.getString("rules")
        );
    }
}