package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.service.game.IGameService;
import it.sevenbits.sevenquizzes.web.model.GameStartResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Handles game related requests
 */
@RestController
public class GameController {
    private final IGameService gameService;

    /**
     * Default constructor
     * @param gameService game service bean
     */
    public GameController(final IGameService gameService) {
        this.gameService = gameService;
    }

    /**
     * Starts a game
     * @return first question id
     */
    @PostMapping(path = "/rooms/{roomId}/game/start")
    public ResponseEntity<GameStartResponse> start() {
        try {
            String questionId = gameService.start();
            GameStartResponse response = new GameStartResponse(questionId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
