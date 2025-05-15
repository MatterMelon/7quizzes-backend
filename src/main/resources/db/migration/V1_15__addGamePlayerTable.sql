CREATE TABLE game_user (
    game_id VARCHAR REFERENCES game(id),
    user_id VARCHAR REFERENCES users(id),
    question_id VARCHAR REFERENCES question(id),
    score INT,
    PRIMARY KEY (game_id, user_id)
);