package it.sevenbits.sevenquizzes.core.service.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.web.model.CreateRoomResponse;
import it.sevenbits.sevenquizzes.web.model.GetRoomsResponse;

import java.util.List;

public interface IRoomService {
    List<GetRoomsResponse> getAllRooms();
    Room getRoomById(String id);
    CreateRoomResponse createRoom(String name, String playerId);
    void leaveRoom(String playerId);
}
