package it.sevenbits.sevenquizzes.core.service.game;

import it.sevenbits.sevenquizzes.core.model.*;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.core.repository.room.IRoomRepository;
import it.sevenbits.sevenquizzes.core.repository.user.IDatabaseUserRepository;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import it.sevenbits.sevenquizzes.exception.FailedToStartGameException;
import it.sevenbits.sevenquizzes.exception.GameIsAlreadyRunningException;
import it.sevenbits.sevenquizzes.web.model.PlayerScoreInfo;
import org.springframework.dao.EmptyResultDataAccessException;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Game service
 */
public class GameService implements IGameService {
    private final IGameRepository gameRepository;
    private final IRoomRepository roomRepository;
    private final IQuestionRepository questionRepository;
    private  final IQuestionService questionService;
    private final IDatabaseUserRepository userRepository;

    /**
     * Default constructor
     * @param gameRepository game repository bean
     * @param roomRepository room repo bean
     * @param questionRepository question repository bean
     * @param questionService question service bean
     * @param userRepository user repository bean
     */
    public GameService(
            final IGameRepository gameRepository,
            final IRoomRepository roomRepository,
            final IQuestionRepository questionRepository,
            final IQuestionService questionService,
            final IDatabaseUserRepository userRepository
    ) {
        this.gameRepository = gameRepository;
        this.roomRepository = roomRepository;
        this.questionRepository = questionRepository;
        this.questionService = questionService;
        this.userRepository = userRepository;
    }

    @Override
    public String start(final String roomId, final String playerId, final int questionCount) throws SQLException {
        if (gameRepository.getGameByRoomId(roomId) != null) {
            throw new GameIsAlreadyRunningException("Game in this room is already running");
        }

        Room room = roomRepository.getRoomById(roomId);
        if (!room.getOwnerId().equals(playerId)) {
            throw new FailedToStartGameException("You must be the owner of the to start the game");
        }

        List<Question> questions = questionRepository.pickRandomQuestions(questionCount);
        String firstQuestionId = questions.getFirst().getQuestionId();

        Game game = gameRepository.createGame(roomId, questionCount);
        gameRepository.fillGameWithQuestions(game.getId(), questions);
        gameRepository.changeGameStatus(game.getId(), GameStatus.IN_PROGRESS);

        List<Player> players = roomRepository.getPlayersInTheRoom(roomId);
        List<String> playerIds = players.stream().map(Player::getPlayerId).toList();

        gameRepository.joinPlayersToTheGame(game.getId(), playerIds, firstQuestionId);

        return firstQuestionId;
    }

    @Override
    public Game getGameByRoomId(final String roomId) {
        return gameRepository.getGameByRoomId(roomId);
    }

    @Override
    public GameInfo getGameInfo(final String roomId) throws SQLException {
        Game game = getGameByRoomId(roomId);
        if (game == null) {
            throw new EmptyResultDataAccessException(1);
        }

        Question question = questionService.getFirstGameQuestion(game.getId());
        return new GameInfo(game, question);
    }

    @Override
    public String getRules() {
        return gameRepository.getRules();
    }

    @Override
    public List<PlayerScoreInfo> getPlayersScore(final String gameId) {
        Map<String, Integer> scores = gameRepository.getPlayerScores(gameId);

        List<PlayerScoreInfo> scoreInfos = new ArrayList<>();
        for (var entry : scores.entrySet()) {
            User user = userRepository.findUserById(entry.getKey());
            PlayerScoreInfo info = new PlayerScoreInfo(user.getUserId(), user.getUsername(), entry.getValue());
            scoreInfos.add(info);
        }

        return scoreInfos;
    }

    @Override
    public String getCurrentQuestionIdForPlayer(final String gameId, final String playerId) {
        return gameRepository.getCurrentQuestionForPlayer(gameId, playerId);
    }

    @Override
    public int getGameQuestionNumber(final String gameId, final String questionId) {
       return gameRepository.getGameQuestionNumber(gameId, questionId);
    }
}
