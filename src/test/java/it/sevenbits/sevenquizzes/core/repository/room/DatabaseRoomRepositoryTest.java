package it.sevenbits.sevenquizzes.core.repository.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.web.model.GetRoomsResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcOperations;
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
        List<GetRoomsResponse> mockResponse = new ArrayList<>();

        when(mockJdbcOperations.query(
                eq("SELECT * FROM room"),
                any(RowMapper.class)
        )).thenReturn(mockResponse);

        roomRepository.getAllRooms();

        verify(mockJdbcOperations, times(1)).query(
                eq("SELECT * FROM room"),
                any(RowMapper.class)
        );
    }

    @Test
    public void getAllRooms_equals() {
        List<GetRoomsResponse> mockResponse = new ArrayList<>();

        when(mockJdbcOperations.query(
                eq("SELECT * FROM room"),
                any(RowMapper.class)
        )).thenReturn(mockResponse);

        List<GetRoomsResponse> actualResponse = roomRepository.getAllRooms();

        assertEquals(mockResponse, actualResponse);
    }

    @Test
    public void getRoomById_calledOnce() {
        Room mockRoom = new Room(
                "8d4fdd17-41ab-46a5-8e77-aec1b151b19d",
                "",
                "7s2vgd23-41ab-46a5-8e77-aec1b151b19d"
        );

        when(mockJdbcOperations.queryForObject(
                eq("SELECT * FROM room WHERE id = ?"),
                any(RowMapper.class),
                eq(mockRoom.getId())
        )).thenReturn(mockRoom);

        roomRepository.getRoomById(mockRoom.getId());

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq("SELECT * FROM room WHERE id = ?"),
                any(RowMapper.class),
                eq(mockRoom.getId())
        );
    }

    @Test
    public void getRoomById_equals() {
        Room mockRoom = new Room(
                "8d4fdd17-41ab-46a5-8e77-aec1b151b19d",
                "",
                "7s2vgd23-41ab-46a5-8e77-aec1b151b19d"
        );

        when(mockJdbcOperations.queryForObject(
                eq("SELECT * FROM room WHERE id = ?"),
                any(RowMapper.class),
                eq(mockRoom.getId())
        )).thenReturn(mockRoom);

        Room actualRoom = roomRepository.getRoomById(mockRoom.getId());

        assertEquals(mockRoom, actualRoom);
    }

    @Test
    public void createRoom_createdSuccessfully() {
        String mockName = "Name";
        String mockPlayerId = UUID.randomUUID().toString();

        roomRepository.createRoom(mockName, mockPlayerId);

        String sql = "INSERT INTO room (id, name, player_id) VALUES (?, ?, ?)";
        verify(mockJdbcOperations, times(1)).update(
                eq(sql),
                anyString(),
                eq(mockName),
                eq(mockPlayerId)
        );
    }

    @Test
    public void createRoom_throwsExceptionWhenAlreadyExists() {
        String mockName = "Name";
        String mockPlayerId = UUID.randomUUID().toString();


        String sql = "INSERT INTO room (id, name, player_id) VALUES (?, ?, ?)";
        doThrow(new DataAccessException("Room already exists") {})
                .when(mockJdbcOperations)
                .update(
                        eq(sql),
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
        String sql = "UPDATE room SET player_id = ? WHERE player_id = ?";
        String mockPlayerId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";

        roomRepository.leaveRoom(mockPlayerId);

        verify(mockJdbcOperations, times(1)).update(
                eq(sql),
                anyString(),
                eq(mockPlayerId)
        );
    }

    @Test
    public void leaveRoom_nothingToLeave() {
        String sql = "UPDATE room SET player_id = ? WHERE player_id = ?";
        String mockPlayerId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";

        doThrow(new DataAccessException("Database error") {})
                .when(mockJdbcOperations)
                .update(
                        eq(sql),
                        anyString(),
                        eq(mockPlayerId)
                );


        assertThrows(DataAccessException.class, () -> {
            roomRepository.leaveRoom(mockPlayerId);
        });
    }
}
