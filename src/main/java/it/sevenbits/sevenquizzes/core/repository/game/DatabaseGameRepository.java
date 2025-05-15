package it.sevenbits.sevenquizzes.core.repository.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.GameStatus;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.exception.RoomNotFoundException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    public void changePlayerScore(final String gameId, final String playerId, final int score) {
        String sql = "UPDATE game_user SET score = ? WHERE game_id = ? AND user_id = ?";
       jdbcOperations.update(sql, score, gameId, playerId);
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
        jdbcOperations.update("DELETE FROM game_question WHERE game_id  = ?", gameId);
        jdbcOperations.update("DELETE FROM game_user WHERE game_id  = ?", gameId);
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

    @Override
    public Map<String, Integer> getPlayerScores(final String gameId) {
        String sql = "SELECT user_id, score FROM game_user WHERE game_id = ?";
        Map<String, Integer> userScores = new HashMap<>();

        jdbcOperations.query(sql, (RowMapper<Map<String, Integer>>) (resultSet, i) -> {
            while (resultSet.next()) {
                String userId = resultSet.getString("user_id");
                int score = resultSet.getInt("score");
                userScores.put(userId, score);
            }
            return null;
        }, gameId);

        return userScores;
    }

    @Override
    public int getPlayerScore(final String gameId, final String playerId) {
        String sql = "SELECT score FROM game_user WHERE game_id = ? AND user_id = ?";
        Integer result = jdbcOperations.queryForObject(sql,
                (resultSet, i) -> resultSet.getInt("score"), gameId, playerId);
        return result != null ? result : 0;
    }

    @Override
    public String getCurrentQuestionForPlayer(final String gameId, final String playerId) {
        String sql = "SELECT question_id FROM game_user WHERE game_id = ? AND user_id = ?";
        return jdbcOperations.queryForObject(sql,
                (resultSet, i) -> resultSet.getString("question_id"),
                gameId, playerId
        );
    }

    @Override
    public int getGameQuestionNumber(final String gameId, final String questionId) {
        String sql = "SELECT question_number FROM game_question WHERE game_id = ? AND question_id = ?";
        Integer result = jdbcOperations.queryForObject(sql,
                (resultSet, i) -> resultSet.getInt("question_number"),
                gameId, questionId
        );
        if (result == null) {
            throw new EmptyResultDataAccessException(1);
        }
        return result;
    }

    @Override
    public void joinPlayersToTheGame(final String gameId, final List<String> playerIds, final String firstQuestionId) {
        for (String playerId : playerIds) {
            jdbcOperations.update(
                    "INSERT INTO game_user (game_id, user_id, question_id, score) VALUES (?, ?, ?, ?)",
                    gameId, playerId, firstQuestionId, 0
            );
        }
    }

    @Override
    public void changeCurrentQuestion(final String gameId, final String playerId, final String newQuestionId) {
        String sql = "UPDATE game_user SET question_id = ? WHERE game_id = ? AND user_id = ?";
        jdbcOperations.update(sql, newQuestionId, gameId, playerId);
    }
}