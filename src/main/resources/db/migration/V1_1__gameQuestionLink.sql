CREATE TABLE game_question (
    game_id VARCHAR NOT NULL,
    question_id VARCHAR NOT NULL,
    PRIMARY KEY (game_id, question_id),
    FOREIGN KEY (game_id) REFERENCES game(id),
    FOREIGN KEY (question_id) REFERENCES question(id)
);