package it.sevenbits.sevenquizzes.core.service.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.web.model.CreateRoomResponse;
import it.sevenbits.sevenquizzes.web.model.GetRoomsResponse;

import java.util.List;

/**
 * Room service interface
 */
public interface IRoomService {
    /**
     * Gets all rooms
     * @return room list
     */
    List<GetRoomsResponse> getAllRooms();

    /**
     * Gets room by its id
     * @param id room id
     * @return room
     */
    Room getRoomById(String id);

    /**
     * Creates room
     * @param name room name
     * @param playerId player host id
     * @return room
     */
    CreateRoomResponse createRoom(String name, String playerId);

    /**
     * Delete player host from the game
     * @param playerId player id
     */
    void leaveRoom(String playerId);
}
