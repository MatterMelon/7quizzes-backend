package it.sevenbits.sevenquizzes.core.service.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.repository.room.IRoomRepository;

import java.util.List;

public class RoomService implements IRoomService {
    private IRoomRepository roomRepository;

    public RoomService(final IRoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public List<Room> getAllRooms() {
        return roomRepository.getAllRooms();
    }

    @Override
    public Room getRoomById(final String id) {
        return roomRepository.getRoomById(id);
    }

    @Override
    public void createRoom(final String id, final String name) {
        roomRepository.createRoom(id, name);
    }
}
