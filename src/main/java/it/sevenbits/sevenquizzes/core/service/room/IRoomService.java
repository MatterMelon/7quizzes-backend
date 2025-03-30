package it.sevenbits.sevenquizzes.core.service.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.web.model.CreateRoomResponse;

import java.util.List;

public interface IRoomService {
    List<Room> getAllRooms();
    Room getRoomById(String id);
    CreateRoomResponse createRoom(String name, String playerId);
    void leaveRoom(String playerId);
}
