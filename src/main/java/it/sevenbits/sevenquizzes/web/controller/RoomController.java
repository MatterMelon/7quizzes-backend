package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.service.room.IRoomService;
import it.sevenbits.sevenquizzes.web.model.CreateRoomRequestBody;
import it.sevenbits.sevenquizzes.web.model.CreateRoomResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RoomController {
    private IRoomService roomService;

    public RoomController(final IRoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping(path = "rooms/")
    public ResponseEntity<List<Room>> getAllRooms() {
        List<Room> rooms = roomService.getAllRooms();
        return ResponseEntity.ok(rooms);
    }

    @GetMapping(path = "rooms/{id}")
    public ResponseEntity<Room> getRoomById(@PathVariable final String id) {
        Room room = roomService.getRoomById(id);
        return ResponseEntity.ok(room);
    }

    @PostMapping(value = "rooms/")
    public ResponseEntity<CreateRoomResponse> createRoom(
            @RequestBody CreateRoomRequestBody requestBody
    ) {
        try {
            CreateRoomResponse response = roomService.createRoom(requestBody.);
        }
    }
}
