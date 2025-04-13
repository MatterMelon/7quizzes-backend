package it.sevenbits.sevenquizzes.core.model;

public class GameInfo {
    private final Game game;
    private final Question question;

    public GameInfo(final Game game, final Question question) {
        this.game = game;
        this.question = question;
    }

    public Game getGame() {
        return game;
    }

    public Question getQuestion() {
        return question;
    }
}
