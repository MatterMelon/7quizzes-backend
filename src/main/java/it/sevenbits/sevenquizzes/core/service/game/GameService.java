package it.sevenbits.sevenquizzes.core.service.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.GameInfo;
import it.sevenbits.sevenquizzes.core.model.GameStatus;
import it.sevenbits.sevenquizzes.core.model.Player;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.model.User;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.core.repository.room.IRoomRepository;
import it.sevenbits.sevenquizzes.core.repository.user.IDatabaseUserRepository;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import it.sevenbits.sevenquizzes.exception.FailedToStartGameException;
import it.sevenbits.sevenquizzes.exception.GameIsAlreadyRunningException;
import it.sevenbits.sevenquizzes.web.model.PlayerScoreInfo;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.scheduling.TaskScheduler;

import java.sql.SQLException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

/**
 * Game service
 */
public class GameService implements IGameService {
    private final IGameRepository gameRepository;
    private final IRoomRepository roomRepository;
    private final IQuestionRepository questionRepository;
    private final IQuestionService questionService;
    private final IDatabaseUserRepository userRepository;
    private final TaskScheduler taskScheduler;
    private final Map<String, ScheduledFuture<?>> scheduledTasks = new ConcurrentHashMap<>();

    /**
     * Default constructor
     * @param gameRepository game repository bean
     * @param roomRepository room repo bean
     * @param questionRepository question repository bean
     * @param questionService question service bean
     * @param userRepository user repository bean
     * @param taskScheduler task scheduler bean
     */
    public GameService(
            final IGameRepository gameRepository,
            final IRoomRepository roomRepository,
            final IQuestionRepository questionRepository,
            final IQuestionService questionService,
            final IDatabaseUserRepository userRepository,
            final TaskScheduler taskScheduler
    ) {
        this.gameRepository = gameRepository;
        this.roomRepository = roomRepository;
        this.questionRepository = questionRepository;
        this.questionService = questionService;
        this.userRepository = userRepository;
        this.taskScheduler = taskScheduler;
    }

    @Override
    public String start(final String roomId, final String playerId, final int questionCount) throws SQLException {
        boolean isAlreadyRunning = roomRepository.hasRunningGame(roomId);

        if (isAlreadyRunning) {
            throw new GameIsAlreadyRunningException("Game in this room is already running");
        }

        Room room = roomRepository.getRoomById(roomId);
        if (!room.getOwnerId().equals(playerId)) {
            throw new FailedToStartGameException("You must be the owner of the to start the game");
        }

        List<Question> questions = questionRepository.pickRandomQuestions(questionCount);
        String firstQuestionId = questions.get(0).getQuestionId();

        Game game = gameRepository.createGame(roomId, questionCount);
        gameRepository.fillGameWithQuestions(game.getId(), questions);
        gameRepository.changeGameStatus(game.getId(), GameStatus.IN_PROGRESS);

        List<Player> players = roomRepository.getPlayersInTheRoom(roomId);
        List<String> playerIds = players.stream().map(Player::getPlayerId).toList();

        gameRepository.joinPlayersToTheGame(game.getId(), playerIds, firstQuestionId);
        OffsetDateTime endGameDateTime = game.getStartDateTime().plusSeconds(game.getTimeLimit());

        scheduleGameEnd(game.getId(), endGameDateTime.toInstant());

        return firstQuestionId;
    }

    @Override
    public Game getGameByRoomId(final String roomId) {
        return gameRepository.getGameByRoomId(roomId);
    }

    @Override
    public GameInfo getGameInfo(final String roomId) throws SQLException {
        Game game = gameRepository.getRunningGameByRoomId(roomId);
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

    @Override
    public void scheduleGameEnd(final String gameId, final Instant endTime) {
        ScheduledFuture<?> future = taskScheduler.schedule(
                () -> gameRepository.changeGameStatus(gameId, GameStatus.FINISHED),
                endTime
        );

        scheduledTasks.put(gameId, future);
    }

    @Override
    public void cancelScheduledGameEnd(final String gameId) {
        ScheduledFuture<?> future = scheduledTasks.remove(gameId);
        if (future != null) {
            future.cancel(false);
        }
    }

    @Override
    public Game getRunningGameByRoomId(final String roomId) {
        Game game = gameRepository.getRunningGameByRoomId(roomId);
        if (game == null) {
            throw new EmptyResultDataAccessException(1);
        }

        return game;
    }


}
