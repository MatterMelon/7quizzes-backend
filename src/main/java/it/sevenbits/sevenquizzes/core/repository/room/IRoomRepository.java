package it.sevenbits.sevenquizzes.core.repository.room;

import it.sevenbits.sevenquizzes.core.model.Room;

import java.util.List;

public interface IRoomRepository {
    List<Room> getAllRooms();
    Room getRoomById(String id);
    void createRoom(String id, String name);
}
