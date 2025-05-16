package it.sevenbits.sevenquizzes.core.repository.room;

import it.sevenbits.sevenquizzes.core.model.Player;
import it.sevenbits.sevenquizzes.core.model.Room;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Database implementation of a room repository
 */
public class DatabaseRoomRepository implements IRoomRepository {
    private JdbcOperations jdbcOperations;

    private String getNextId() {
        return UUID.randomUUID().toString();
    }


    /**
     * Default constructor
     * @param jdbcOperations jdbcOperations
     */
    public DatabaseRoomRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public List<Room> getAllRooms() {
        Map<String, List<Player>> playersByRoomId = new HashMap<>();

        jdbcOperations.query(
                "SELECT room_id, player_id FROM room_player",
                rs -> {
                    String roomId = rs.getString("room_id");
                    Player player = new Player(rs.getString("player_id"));
                    playersByRoomId
                            .computeIfAbsent(roomId, k -> new ArrayList<>())
                            .add(player);
                });

        return jdbcOperations.query(
                "SELECT id, owner_id, name FROM room",
                (rs, rowNum) -> new Room(
                        rs.getString("id"),
                        rs.getString("owner_id"),
                        rs.getString("name"),
                        playersByRoomId.getOrDefault(rs.getString("id"), Collections.emptyList())
                ));
    }

    @Override
    public Room getRoomById(final String roomId) {
        Room room = jdbcOperations.queryForObject(
                "SELECT id, name, owner_id FROM room WHERE id = ?",
                (resultSet, i) -> new Room(
                        resultSet.getString("id"),
                        resultSet.getString("owner_id"),
                        resultSet.getString("name")
                ),
                roomId
        );

        List<Player> players = jdbcOperations.query(
                "SELECT player_id FROM room_player WHERE room_id = ?",
                (resultSet, i) -> new Player(resultSet.getString("player_id")),
                roomId
        );

        assert room != null;
        room.setPlayers(players);

        return room;
    }

    @Override
    public Room createRoom(final String name, final String playerId) {
        String id = getNextId();
        jdbcOperations.update("INSERT INTO room (id, name, owner_id) VALUES (?, ?, ?)", id, name, playerId);
        jdbcOperations.update("INSERT INTO room_player (room_id, player_id) VALUES (?, ?)", id, playerId);
        Player host = new Player(playerId);
        List<Player> players = new ArrayList<>();
        players.add(host);
        return new Room(id, playerId, name, players);
    }

    @Override
    public int leaveRoom(final String playerId) {
        return jdbcOperations.update(
                "DELETE FROM room_player WHERE player_id = ?",
                playerId
        );
    }

    @Override
    public Room getRoomByHostId(final String hostPlayerId) {
        try {
            return jdbcOperations.queryForObject(
                    "SELECT * FROM room WHERE owner_id = ?", (resultSet, i) -> {
                        String id = resultSet.getString("id");
                        String name = resultSet.getString("name");
                        String playerId = resultSet.getString("owner_id");
                        return new Room(id, playerId, name);
                    }, hostPlayerId
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public Room getRoomByPlayerId(final String playerId) {
        try {
            return jdbcOperations.queryForObject(
                    "SELECT * FROM room WHERE id = (SELECT room_id FROM room_player WHERE player_id = ? LIMIT 1)", (resultSet, i) -> {
                        String id = resultSet.getString("id");
                        String name = resultSet.getString("name");
                        String ownerId = resultSet.getString("owner_id");
                        return new Room(id, ownerId, name);
                    }, playerId
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void deleteRoomById(final String roomId) {
        jdbcOperations.update("DELETE FROM room WHERE id = ?", roomId);
        jdbcOperations.update("DELETE FROM room_player WHERE room_id = ?", roomId);
    }

    @Override
    public void joinRoom(final String roomId, final String playerId) {
        String sql = "INSERT INTO room_player (room_id, player_id) VALUES (?, ?)";
        jdbcOperations.update(sql, roomId, playerId);
    }

    @Override
    public List<Player> getPlayersInTheRoom(final String roomId) {
        String sql = "SELECT * FROM room_player WHERE room_id = ?";
        return jdbcOperations.query(sql, (resultSet, i) -> {
            String playerId = resultSet.getString("player_id");
            return new Player(playerId);
        }, roomId);
    }

    @Override
    public boolean hasRunningGame(final String roomId) {
        String sql = "SELECT COUNT(*) AS count FROM game WHERE room_id = ? AND status = 'IN_PROGRESS'";
        List<Integer> result = jdbcOperations.query(sql, (resultSet, i) -> resultSet.getInt("count"), roomId);
        int count = result.get(0);

        return count > 0;
    }
}
