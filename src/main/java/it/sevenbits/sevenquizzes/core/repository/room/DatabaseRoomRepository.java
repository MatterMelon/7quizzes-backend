package it.sevenbits.sevenquizzes.core.repository.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import org.springframework.jdbc.core.JdbcOperations;

import java.util.List;

public class DatabaseRoomRepository implements IRoomRepository {
    private JdbcOperations jdbcOperations;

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
                    return new Room(id, name);
                });
    }

    @Override
    public Room getRoomById(final String roomId) {
        return jdbcOperations.queryForObject(
                "SELECT * FROM room WHERE id = ?", (resultSet, i) -> {
                    String id = resultSet.getString("id");
                    String name = resultSet.getString("name");
                    return new Room(id, name);
                }, roomId
        );
    }

    @Override
    public void createRoom(final String id, final String name) {
        jdbcOperations.update("INSERT INTO room (id, name) VALUES (? , ?)", id, name);
    }
}
