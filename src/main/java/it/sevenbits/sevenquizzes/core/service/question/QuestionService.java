package it.sevenbits.sevenquizzes.core.service.question;

import it.sevenbits.sevenquizzes.core.model.AnswerInfo;
import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.GameStatus;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.repository.question.IQuestionRepository;
import it.sevenbits.sevenquizzes.core.repository.room.IRoomRepository;
import it.sevenbits.sevenquizzes.exception.QuestionNotFoundException;
import it.sevenbits.sevenquizzes.exception.UserExistsInAnotherRoomException;
import org.springframework.dao.EmptyResultDataAccessException;

import java.sql.SQLException;
import java.util.List;

/**
 * Question service interface
 */
public class QuestionService implements IQuestionService {
    private final IQuestionRepository questionRepository;
    private final IGameRepository gameRepository;
    private final IRoomRepository roomRepository;

    /**
     * Default constructor
     * @param questionRepository question repository bean
     * @param gameRepository game repository bean
     * @param roomRepository room repo bean
     */
    public QuestionService(
            final IQuestionRepository questionRepository,
            final IGameRepository gameRepository,
            final IRoomRepository roomRepository) {
        this.questionRepository = questionRepository;
        this.gameRepository = gameRepository;
        this.roomRepository = roomRepository;
    }

    @Override
    public Question getQuestionById(final String id) throws Exception {
        return questionRepository.getQuestionById(id);
    }

    @Override
    public AnswerInfo answer(final String roomId, final String playerId, final String questionId, final String answerId) throws Exception {
        Room room  = roomRepository.getRoomByPlayerId(playerId);
        boolean isPlayerInThisRoom = room != null && room.getId().equals(roomId);

        if (!isPlayerInThisRoom) {
            throw new UserExistsInAnotherRoomException("Cannot answer in this room");
        }

        Game game = gameRepository.getRunningGameByRoomId(roomId);
        if (game == null) {
            throw new EmptyResultDataAccessException(1);
        }

        String actualQuestionId = gameRepository.getCurrentQuestionForPlayer(game.getId(), playerId);

        int playerScore = gameRepository.getPlayerScore(game.getId(), playerId);

        if (!actualQuestionId.equals(questionId)) {
            return new AnswerInfo(false, null, actualQuestionId, playerScore);
        }

        Question question = questionRepository.getQuestionById(questionId);
        String correctAnswerId = question.getCorrectAnswerId();


        if (correctAnswerId.equals(answerId)) {
            int newScore = playerScore + question.getScore();
            gameRepository.changePlayerScore(game.getId(), playerId, newScore);
            playerScore = newScore;
        }
        
        String nextQuestionId;
        if (game.getStatus().equals(GameStatus.FINISHED)) {
            nextQuestionId = null;
        } else {
            nextQuestionId = getNextGameQuestionId(game.getId(), questionId);
        }

        gameRepository.changeCurrentQuestion(game.getId(), playerId, nextQuestionId);

        boolean haveAllPlayersAnswered = gameRepository.haveAllPlayersAnswered(game.getId());
        if (haveAllPlayersAnswered) {
            gameRepository.changeGameStatus(game.getId(), GameStatus.FINISHED);
        }

        return new AnswerInfo(true, question, nextQuestionId, playerScore);
    }

    @Override
    public String getNextGameQuestionId(final String gameId, final String currentQuestionId) throws SQLException {
        return questionRepository.getNextGameQuestionId(gameId, currentQuestionId);
    }

    @Override
    public Question getFirstGameQuestion(final String gameId) throws SQLException {
        return questionRepository.getFirstGameQuestion(gameId);
    }

    @Override
    public Question getGameQuestionById(final String roomId, final String questionId) throws Exception {
        Game game = gameRepository.getRunningGameByRoomId(roomId);

        List<Question> gameQuestions = questionRepository.getQuestionsByGameId(game.getId());
        List<String> gameQuestionIds = gameQuestions.stream()
                .map(e -> e.getQuestionId())
                .toList();

        if (!gameQuestionIds.contains(questionId)) {
            throw new QuestionNotFoundException("Question with such id do not exists in the game");
        }

        return questionRepository.getQuestionById(questionId);
    }
}
