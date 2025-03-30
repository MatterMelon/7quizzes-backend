package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.service.room.IRoomService;
import it.sevenbits.sevenquizzes.web.model.CreateRoomRequestBody;
import it.sevenbits.sevenquizzes.web.model.CreateRoomResponse;
import it.sevenbits.sevenquizzes.web.model.GetRoomResponse;
import it.sevenbits.sevenquizzes.web.model.PlayerId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RoomController {
    private IRoomService roomService;

    public RoomController(final IRoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping(path = "/rooms")
    public ResponseEntity<List<Room>> getAllRooms() {
        List<Room> rooms = roomService.getAllRooms();
        return ResponseEntity.ok(rooms);
    }

    @GetMapping(path = "/rooms/{id}")
    public ResponseEntity<GetRoomResponse> getRoomById(@PathVariable final String id) {
        Room room = roomService.getRoomById(id);
        GetRoomResponse response = new GetRoomResponse(room.getId(), room.getName(), room.getPlayerId());
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/rooms")
    public ResponseEntity<CreateRoomResponse> createRoom(
            @RequestBody CreateRoomRequestBody requestBody
    ) {
        try {
            CreateRoomResponse response = roomService.createRoom(
                    requestBody.getRoomName(),
                    requestBody.getPlayerId()
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping(value = "/rooms/leave")
    public ResponseEntity<Void> leaveRoom(@RequestBody final PlayerId playerId) {
        roomService.leaveRoom(playerId.getPlayerId());
        return ResponseEntity.ok().build();
    }
}
