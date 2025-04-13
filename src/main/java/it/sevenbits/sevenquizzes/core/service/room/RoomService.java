package it.sevenbits.sevenquizzes.core.service.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.repository.room.IRoomRepository;
import it.sevenbits.sevenquizzes.web.model.CreateRoomResponse;
import it.sevenbits.sevenquizzes.web.model.GetRoomsResponse;

import java.util.List;

/**
 * Room service implementation
 */
public class RoomService implements IRoomService {
    private IRoomRepository roomRepository;

    /**
     * Default constructor
     * @param roomRepository room repo
     */
    public RoomService(final IRoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public List<GetRoomsResponse> getAllRooms() {
        return roomRepository.getAllRooms();
    }

    @Override
    public Room getRoomById(final String id) {
        return roomRepository.getRoomById(id);
    }

    @Override
    public Room createRoom(final String name, final String playerId) {
        return roomRepository.createRoom(name, playerId);
    }

    @Override
    public void leaveRoom(final String playerId) {
        roomRepository.leaveRoom(playerId);
    }
}
