package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.service.game.IGameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

/**
 * Handles game related requests
 */
@Controller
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
    @RequestMapping(path = "/rooms/{roomId}/game/start", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Map<String, String>> start() {
        try {
            Map<String, String> response = new HashMap<>();
            String questionId = gameService.start();
            response.put("questionId", questionId);
            return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(response);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
