package it.sevenbits.sevenquizzes.core.service.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.repository.room.IRoomRepository;
import it.sevenbits.sevenquizzes.core.repository.user.IDatabaseUserRepository;
import it.sevenbits.sevenquizzes.exception.UserNotInTheRoomExceprion;
import it.sevenbits.sevenquizzes.exception.UserExistsInAnotherRoomException;

import java.util.List;

/**
 * Room service implementation
 */
public class RoomService implements IRoomService {
    private IRoomRepository roomRepository;
    private IDatabaseUserRepository databaseUserRepository;

    /**
     * Default constructor
     * @param roomRepository room repo
     */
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
    public Room createRoom(final String name, final String playerId) {
        if (roomRepository.getRoomByHostId(playerId) != null) {
            throw new UserExistsInAnotherRoomException("Player with provided id in another room, need to leave first");
        }
        return roomRepository.createRoom(name, playerId);
    }

    @Override
    public void leaveRoom(final String playerId) {
        boolean playerNotInTheRoom = roomRepository.getRoomByHostId(playerId) == null;
        if (playerNotInTheRoom) {
            throw new UserNotInTheRoomExceprion("Not exists");
        }
        roomRepository.leaveRoom(playerId);

        Room room = roomRepository.getRoomByHostId(playerId);
        if (room.getOwnerId().equals(playerId)) {
            roomRepository.deleteRoomById(room.getId());
        }
    }
}
