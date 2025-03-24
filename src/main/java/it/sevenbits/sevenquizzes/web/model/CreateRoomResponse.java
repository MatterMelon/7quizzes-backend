package it.sevenbits.sevenquizzes.web.model;

public class CreateRoomResponse {
    private final String roomId;
    private final String roomName;

    public CreateRoomResponse(final String id, final String name) {
        this.roomId = id;
        this.roomName = name;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }
}
