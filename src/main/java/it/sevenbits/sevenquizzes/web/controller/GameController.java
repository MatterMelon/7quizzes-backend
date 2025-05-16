package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.service.game.IGameService;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import it.sevenbits.sevenquizzes.exception.FailedToStartGameException;
import it.sevenbits.sevenquizzes.exception.GameIsAlreadyRunningException;
import it.sevenbits.sevenquizzes.exception.RoomNotFoundException;
import it.sevenbits.sevenquizzes.web.model.GameInfoResponse;
import it.sevenbits.sevenquizzes.web.model.GameStartResponse;
import it.sevenbits.sevenquizzes.web.model.PlayerScoreInfo;
import it.sevenbits.sevenquizzes.web.model.RulesResponse;
import it.sevenbits.sevenquizzes.web.security.AuthRoleRequired;
import it.sevenbits.sevenquizzes.web.security.IUserCredentials;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.List;

/**
 * Handles game related requests
 */
@RestController
public class GameController {
    private final IGameService gameService;
    private final IQuestionService questionService;
    private final int questionCount = 4;

    /**
     * Default constructor
     * @param gameService game service bean
     * @param questionService questionService
     */
    public GameController(final IGameService gameService, final IQuestionService questionService) {
        this.gameService = gameService;
        this.questionService = questionService;
    }

    /**
     * Gets info about the game
     * @param roomId game's room id
     * @param userCredentials user credentials
     * @return game info dto
     * @throws SQLException exception
     */
    @GetMapping(path = "rooms/{roomId}/game")
    @AuthRoleRequired("USER")
    public ResponseEntity<GameInfoResponse> getGameInfo(
            @PathVariable final String roomId,
            final IUserCredentials userCredentials) throws SQLException {
        try {
            Game game = gameService.getRunningGameByRoomId(roomId);
            String currentQuestionId = gameService.getCurrentQuestionIdForPlayer(game.getId(), userCredentials.getId());
            int currentQuestionNumber = gameService.getGameQuestionNumber(game.getId(), currentQuestionId);
            List<PlayerScoreInfo> playerScoreInfos = gameService.getPlayersScore(game.getId());

            GameInfoResponse response = new GameInfoResponse(
                    game.getStatus(),
                    currentQuestionId,
                    currentQuestionNumber,
                    game.getQuestionCount(),
                    playerScoreInfos
            );

            return ResponseEntity.ok(response);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    /**
     * Starts a game
     * @param roomId room id
     * @param userCredentials user credentials
     * @return first question id
     */
    @PostMapping(path = "/rooms/{roomId}/game/start")
    @AuthRoleRequired("USER")
    public ResponseEntity<GameStartResponse> start(
            @PathVariable final String roomId,
            final IUserCredentials userCredentials
            ) {
        try {
            String questionId = gameService.start(roomId, userCredentials.getId(), questionCount);
            GameStartResponse response = new GameStartResponse(questionId);
            return ResponseEntity.ok(response);
        } catch (RoomNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (GameIsAlreadyRunningException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (FailedToStartGameException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Get game rules
     * @return game rules response
     */
    @GetMapping(value = "/rules")
    public ResponseEntity<RulesResponse> getRules() {
        try {
            String rules = gameService.getRules();
            return ResponseEntity.ok(new RulesResponse(rules));
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
