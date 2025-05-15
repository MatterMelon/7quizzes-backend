package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.service.room.IRoomService;
import it.sevenbits.sevenquizzes.exception.UserNotInTheRoomExceprion;
import it.sevenbits.sevenquizzes.exception.UserExistsInAnotherRoomException;
import it.sevenbits.sevenquizzes.web.model.CreateRoomRequestBody;
import it.sevenbits.sevenquizzes.web.model.CreateRoomResponse;
import it.sevenbits.sevenquizzes.web.model.GetRoomResponse;
import it.sevenbits.sevenquizzes.web.model.GetRoomsResponse;
import it.sevenbits.sevenquizzes.web.security.AuthRoleRequired;
import it.sevenbits.sevenquizzes.web.security.IUserCredentials;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Room controller
 */
@RestController
public class RoomController {
    private IRoomService roomService;

    /**
     * Default constructor
     * @param roomService roomService
     */
    public RoomController(final IRoomService roomService) {
        this.roomService = roomService;
    }

    /**
     * Gets all rooms
     * @return GetRoomsResponse dto
     */
    @GetMapping(path = "/rooms")
    @AuthRoleRequired("USER")
    public ResponseEntity<List<GetRoomsResponse>> getAllRooms() {
        List<Room> rooms = roomService.getAllRooms();
        List<GetRoomsResponse> response = rooms.stream().map(
                room -> new GetRoomsResponse(room.getId(), room.getName())
        ).toList();
        return ResponseEntity.ok(response);
    }

    /**
     * Gets a room by its id
     * @param id room id
     * @return GetRoomResponse DTO
     */
    @GetMapping(path = "/rooms/{id}")
    @AuthRoleRequired("USER")
    public ResponseEntity<GetRoomResponse> getRoomById(@PathVariable final String id) {
        try {
            Room room = roomService.getRoomById(id);
            GetRoomResponse response = new GetRoomResponse(room.getId(), room.getOwnerId(), room.getName(), room.getPlayers());
            return ResponseEntity.ok(response);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    /**
     * Creates a room
     * @param requestBody CreateRoomRequestBody dto
     * @param userCredentials user credentials
     * @return CreateRoomResponse dto
     */
    @PostMapping(value = "/rooms")
    @AuthRoleRequired("USER")
    public ResponseEntity<CreateRoomResponse> createRoom(
            @RequestBody final CreateRoomRequestBody requestBody,
            final IUserCredentials userCredentials
    ) {
        try {
            Room room = roomService.createRoom(
                    requestBody.getRoomName(),
                    userCredentials.getId()
            );
            CreateRoomResponse response = new CreateRoomResponse(room.getId(), room.getOwnerId(), room.getName(), room.getPlayers());
            return ResponseEntity.ok(response);
        } catch (UserExistsInAnotherRoomException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Join player to the room
     * @param id room id
     * @param userCredentials user credentials
     * @return void
     */
    @PostMapping(value = "/rooms/{id}/join")
    @AuthRoleRequired("USER")
    public ResponseEntity<Void> joinRoom(@PathVariable final String id, final IUserCredentials userCredentials) {
        try {
            roomService.joinRoom(id, userCredentials.getId());
            return ResponseEntity.ok().build();
        } catch (UserExistsInAnotherRoomException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Delete a player form a room
     * @param userCredentials user credentials
     * @return void
     */
    @PostMapping(value = "/rooms/leave")
    @AuthRoleRequired("USER")
    public ResponseEntity<Void> leaveRoom(final IUserCredentials userCredentials) {
        try {
            roomService.leaveRoom(userCredentials.getId());
            return ResponseEntity.ok().build();
        } catch (UserNotInTheRoomExceprion e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

    }
}
