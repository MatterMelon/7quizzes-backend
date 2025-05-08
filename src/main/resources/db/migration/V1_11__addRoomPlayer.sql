CREATE TABLE room_player (
    room_id varchar NOT NULL,
    player_id varchar NOT NULL,
    PRIMARY KEY (room_id, player_id),
    CONSTRAINT fk_room_player_room
        FOREIGN KEY (room_id)
        REFERENCES room(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_room_player_user
        FOREIGN KEY (player_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);