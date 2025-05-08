package it.sevenbits.sevenquizzes.core.repository.room;

import it.sevenbits.sevenquizzes.core.model.Player;
import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.web.model.GetRoomsResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.jdbc.core.RowMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class DatabaseRoomRepositoryTest {
    private JdbcOperations mockJdbcOperations;
    private IRoomRepository roomRepository;

    @BeforeEach
    public void setup() {
        mockJdbcOperations = mock(JdbcOperations.class);
        roomRepository = new DatabaseRoomRepository(mockJdbcOperations);
    }

    @Test
    public void getAllRooms_calledOnce() {

        doNothing().when(mockJdbcOperations).query(
                eq("SELECT room_id, player_id FROM room_player"),
                any(RowCallbackHandler.class)
        );

        roomRepository.getAllRooms();

        // Проверяем вызовы
        verify(mockJdbcOperations).query(
                eq("SELECT room_id, player_id FROM room_player"),
                any(RowCallbackHandler.class)
        );
    }

    @Test
    public void getAllRooms_equals() {
        List<Room> mockResponse = new ArrayList<>();

        when(mockJdbcOperations.query(
                eq("SELECT * FROM room"),
                any(RowMapper.class)
        )).thenReturn(mockResponse);

        List<Room> actualResponse = roomRepository.getAllRooms();

        assertEquals(mockResponse, actualResponse);
    }

    @Test
    public void getRoomById_calledOnce() {
        Room mockRoom = new Room(
                "8d4fdd17-41ab-46a5-8e77-aec1b151b19d",
                "1a4fdd17-41ab-46a5-8e77-aec1b151b19d",
                "7s2vgd23-41ab-46a5-8e77-aec1b151b19d"
        );

        List<Player> mockPlayers = new ArrayList<>();

        when(mockJdbcOperations.queryForObject(
                eq("SELECT id, name, owner_id FROM room WHERE id = ?"),
                any(RowMapper.class),
                eq(mockRoom.getId())
        )).thenReturn(mockRoom);

        when(mockJdbcOperations.query(
                eq("SELECT player_id FROM room_player WHERE room_id = ?"),
                any(RowMapper.class),
                eq(mockRoom.getId())
        )).thenReturn(mockPlayers);

        roomRepository.getRoomById(mockRoom.getId());

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq("SELECT id, name, owner_id FROM room WHERE id = ?"),
                any(RowMapper.class),
                eq(mockRoom.getId())
        );

        verify(mockJdbcOperations, times(1)).query(
                eq("SELECT player_id FROM room_player WHERE room_id = ?"),
                any(RowMapper.class),
                eq(mockRoom.getId())
        );
    }

    @Test
    public void getRoomById_equals() {
        Room mockRoom = new Room(
                "8d4fdd17-41ab-46a5-8e77-aec1b151b19d",
                "1a4fdd17-41ab-46a5-8e77-aec1b151b19d",
                "7s2vgd23-41ab-46a5-8e77-aec1b151b19d"
        );

        List<Player> mockPlayers = new ArrayList<>();

        when(mockJdbcOperations.queryForObject(
                eq("SELECT id, name, owner_id FROM room WHERE id = ?"),
                any(RowMapper.class),
                eq(mockRoom.getId())
        )).thenReturn(mockRoom);

        when(mockJdbcOperations.query(
                eq("SELECT player_id FROM room_player WHERE room_id = ?"),
                any(RowMapper.class),
                eq(mockRoom.getId())
        )).thenReturn(mockPlayers);

        Room actualRoom = roomRepository.getRoomById(mockRoom.getId());

        assertEquals(mockRoom, actualRoom);
    }

    @Test
    public void createRoom_createdSuccessfully() {
        String mockName = "Name";
        String mockPlayerId = UUID.randomUUID().toString();

        roomRepository.createRoom(mockName, mockPlayerId);

        String sqlRoom = "INSERT INTO room (id, name, owner_id) VALUES (?, ?, ?)";
        String sqlRoomPlayer = "INSERT INTO room_player (room_id, player_id) VALUES (?, ?)";

        verify(mockJdbcOperations, times(1)).update(
                eq(sqlRoom),
                anyString(),
                eq(mockName),
                eq(mockPlayerId)
        );

        verify(mockJdbcOperations, times(1)).update(
                eq(sqlRoomPlayer),
                anyString(),
                eq(mockPlayerId)
        );
    }

    @Test
    public void createRoom_throwsExceptionWhenAlreadyExists() {
        String mockName = "Name";
        String mockPlayerId = UUID.randomUUID().toString();

        String sqlRoom = "INSERT INTO room (id, name, owner_id) VALUES (?, ?, ?)";

        doThrow(new DataAccessException("Room already exists") {})
                .when(mockJdbcOperations)
                .update(
                        eq(sqlRoom),
                        anyString(),
                        eq(mockName),
                        eq(mockPlayerId)
                );

        assertThrows(DataAccessException.class, () -> {
            roomRepository.createRoom(mockName, mockPlayerId);
        });
    }

    @Test
    public void leaveRoom_leftSuccessfully() {
        String sql = "DELETE FROM room_player WHERE player_id = ?";
        String mockPlayerId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";

        roomRepository.leaveRoom(mockPlayerId);

        verify(mockJdbcOperations, times(1)).update(
                eq(sql),
                eq(mockPlayerId)
        );
    }

    @Test
    public void leaveRoom_nothingToLeave() {
        String sql = "DELETE FROM room_player WHERE player_id = ?";
        String mockPlayerId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";

        when(mockJdbcOperations.update(
                eq(sql),
                eq(mockPlayerId)
        )).thenReturn(0);

        int updatedRows = roomRepository.leaveRoom(mockPlayerId);

        assertEquals(0, updatedRows);
    }
}
