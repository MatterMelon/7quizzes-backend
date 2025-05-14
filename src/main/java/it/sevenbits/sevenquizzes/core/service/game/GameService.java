package it.sevenbits.sevenquizzes.core.service.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.GameInfo;
import it.sevenbits.sevenquizzes.core.model.GameStatus;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.core.repository.room.IRoomRepository;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import it.sevenbits.sevenquizzes.exception.FailedToStartGameException;
import it.sevenbits.sevenquizzes.exception.GameIsAlreadyRunningException;
import org.springframework.dao.EmptyResultDataAccessException;

import java.sql.SQLException;
import java.util.List;

/**
 * Game service
 */
public class GameService implements IGameService {
    private final IGameRepository gameRepository;
    private final IRoomRepository roomRepository;
    private final IQuestionRepository questionRepository;
    private  final IQuestionService questionService;

    /**
     * Default constructor
     * @param gameRepository game repository bean
     * @param roomRepository room repo bean
     * @param questionRepository question repository bean
     * @param questionService question service bean
     */
    public GameService(
            final IGameRepository gameRepository,
            final IRoomRepository roomRepository,
            final IQuestionRepository questionRepository,
            final IQuestionService questionService
    ) {
        this.gameRepository = gameRepository;
        this.roomRepository = roomRepository;
        this.questionRepository = questionRepository;
        this.questionService = questionService;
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

        Game game = gameRepository.createGame(roomId, questionCount);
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
}
