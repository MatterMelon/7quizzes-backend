package it.sevenbits.sevenquizzes.core.repository.room;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.web.model.GetRoomsResponse;

import java.util.List;

/**
 * Room repo interface
 */
public interface IRoomRepository {
    /**
     * Gets all rooms from db
     * @return rooms list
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
     * @param name name of the room
     * @param playerId player host id
     * @return room
     */
    Room createRoom(String name, String playerId);

    /**
     * Deletes player host form the room
     * @param playerId player id
     */
    void leaveRoom(String playerId);
}
