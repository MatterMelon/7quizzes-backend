package it.sevenbits.sevenquizzes.core.repository.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.web.model.GetRoomsResponse;

import java.util.List;

public interface IRoomRepository {
    List<GetRoomsResponse> getAllRooms();
    Room getRoomById(String id);
    Room createRoom(String name, String playerId);
    void leaveRoom(String playerId);
}
