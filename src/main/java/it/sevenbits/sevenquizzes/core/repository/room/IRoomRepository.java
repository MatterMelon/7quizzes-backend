package it.sevenbits.sevenquizzes.core.repository.room;

import it.sevenbits.sevenquizzes.core.model.Player;
import it.sevenbits.sevenquizzes.core.model.Room;

import java.util.List;

/**
 * Room repo interface
 */
public interface IRoomRepository {
    /**
     * Gets all rooms from db
     * @return rooms list
     */
    List<Room> getAllRooms();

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
     * @return number of updated rows
     */
    int leaveRoom(String playerId);

    /**
     * Gets room by id of the host player
     * @param playerId host id
     * @return room
     */
    Room getRoomByHostId(String playerId);

    /**
     * Gets a room that player is connected to
     * @param playerId player id
     * @return room
     */
    Room getRoomByPlayerId(String playerId);

    /**
     * Delete room
     * @param roomId roomId
     */
    void deleteRoomById(String roomId);

    /**
     * Joins a player to the room
     * @param roomId room id
     * @param playerId player id
     */
    void joinRoom(String roomId, String playerId);

    /**
     * Gets a list of players in the room
     * @param roomId room id
     * @return players in the room
     */
    List<Player> getPlayersInTheRoom(String roomId);

    /**
     * Checks if room has a running game
     * @param roomId room id
     * @return true if room has a running game and false otherwise
     */
    boolean hasRunningGame(String roomId);
}
