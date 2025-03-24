package it.sevenbits.sevenquizzes.core.service.room;

import it.sevenbits.sevenquizzes.core.model.Room;

import java.util.List;

public interface IRoomService {
    List<Room> getAllRooms();
    Room getRoomById(String id);
    void createRoom(String id, String name);
}
