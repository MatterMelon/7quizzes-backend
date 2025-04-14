package it.sevenbits.sevenquizzes.core.repository.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;

import java.util.List;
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
        return jdbcOperations.query(
                "SELECT * FROM room",
                (resultSet, i) -> {
                    String id = resultSet.getString("id");
                    String name = resultSet.getString("name");
                    String playerId = resultSet.getString("player_id");
                    return new Room(id, name, playerId);
                });
    }

    @Override
    public Room getRoomById(final String roomId) {
        return jdbcOperations.queryForObject(
                "SELECT * FROM room WHERE id = ?", (resultSet, i) -> {
                    String id = resultSet.getString("id");
                    String name = resultSet.getString("name");
                    String playerId = resultSet.getString("player_id");
                    return new Room(id, name, playerId);
                }, roomId
        );
    }

    @Override
    public Room createRoom(final String name, final String playerId) {
        String id = getNextId();
        jdbcOperations.update("INSERT INTO room (id, name, player_id) VALUES (?, ?, ?)", id, name, playerId);
        return new Room(id, name, playerId);
    }

    @Override
    public void leaveRoom(final String playerId) {
        jdbcOperations.update(
                "UPDATE room SET player_id = ? WHERE player_id = ?",
                "",
                playerId
        );
    }

    @Override
    public Room getRoomByHostId(final String hostPlayerId) {
        try {
            return jdbcOperations.queryForObject(
                    "SELECT * FROM room WHERE player_id = ?", (resultSet, i) -> {
                        String id = resultSet.getString("id");
                        String name = resultSet.getString("name");
                        String playerId = resultSet.getString("player_id");
                        return new Room(id, name, playerId);
                    }, hostPlayerId
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }

    }
}
