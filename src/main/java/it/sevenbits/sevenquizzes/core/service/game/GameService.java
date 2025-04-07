package it.sevenbits.sevenquizzes.core.service.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.GameStatus;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import it.sevenbits.sevenquizzes.exception.GameIsAlreadyRunningException;
import it.sevenbits.sevenquizzes.web.model.GameInfoResponse;
import it.sevenbits.sevenquizzes.web.model.PlayerScoreInfo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Game service
 */
public class GameService implements IGameService {
    private final IGameRepository gameRepository;
    private final IQuestionRepository questionRepository;
    private  final IQuestionService questionService;

    /**
     * Default constructor
     * @param gameRepository game repository bean
     * @param questionRepository question repository bean
     * @param questionService question service bean
     */
    public GameService(
            final IGameRepository gameRepository,
            final IQuestionRepository questionRepository,
            final IQuestionService questionService
    ) {
        this.gameRepository = gameRepository;
        this.questionRepository = questionRepository;
        this.questionService = questionService;
    }

    @Override
    public String start(final String roomId, final String playerId, final int questionCount) throws SQLException {
        if (gameRepository.getGameByRoomId(roomId) != null) {
            throw new GameIsAlreadyRunningException("Game in this room is already running");
        }
        Game game = gameRepository.createGame(roomId, playerId);
        List<Question> questions = questionRepository.pickRandomQuestions(questionCount);
        gameRepository.fillGameWithQuestions(game.getId(), questions);
        gameRepository.changeGameStatus(game.getId(), GameStatus.IN_PROGRESS);
        return questions.get(0).getQuestionId();
    }

    @Override
    public Game getGameByRoomId(final String roomId) {
        return gameRepository.getGameByRoomId(roomId);
    }

    @Override
    public GameInfoResponse getGameInfo(final String roomId) throws SQLException {
        Game game = getGameByRoomId(roomId);
        Question question = questionService.getFirstGameQuestion(game.getId());

        PlayerScoreInfo playerScore = new PlayerScoreInfo(game.getPlayerId(), game.getTotalScore());
        ArrayList<PlayerScoreInfo> playerScoreInfoArrayList = new ArrayList<>();
        playerScoreInfoArrayList.add(playerScore);

        return new GameInfoResponse(
                game.getStatus(),
                question.getQuestionId(),
                0,
                4,
                playerScoreInfoArrayList
        );
    }
}
