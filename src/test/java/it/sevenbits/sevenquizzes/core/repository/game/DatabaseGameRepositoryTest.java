package it.sevenbits.sevenquizzes.core.repository.game;

import it.sevenbits.sevenquizzes.core.model.*;
import it.sevenbits.sevenquizzes.exception.RoomNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;

import java.time.OffsetDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class DatabaseGameRepositoryTest {
    private IGameRepository databaseGameRepository;
    private JdbcOperations mockJdbcOperations;

    @BeforeEach
    public void setup() {
        mockJdbcOperations = mock(JdbcOperations.class);
        databaseGameRepository = new DatabaseGameRepository(mockJdbcOperations);
    }

    @Test
    public void getGames_calledOnce() {
        when(mockJdbcOperations.query(
                anyString(),
                any(RowMapper.class)
        )).thenReturn(new ArrayList<>());

        databaseGameRepository.getGames();

        verify(mockJdbcOperations, times(1)).query(
                eq("SELECT * from game"),
                any(RowMapper.class)
        );
    }

    @Test
    public void getGames_same() {
        List<Game> mockGameList = new ArrayList<>();

        when(mockJdbcOperations.query(
                anyString(),
                any(RowMapper.class)
        )).thenReturn(mockGameList);

        List<Game> actualGameList = databaseGameRepository.getGames();

        assertSame(mockGameList, actualGameList);
    }

    @Test
    public void getGames_throwException() {
        doThrow(new DataAccessException("Database error") {})
                .when(mockJdbcOperations)
                .query(
                        anyString(),
                        any(RowMapper.class)
                );

        assertThrows(DataAccessException.class, () -> {
            databaseGameRepository.getGames();
        });
    }

    @Test
    public void getGameById_calledOnce() {
        String mockGameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        String mockRoomId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        int mockQuestionCount = 4;
        OffsetDateTime mockStartDateTime = OffsetDateTime.now();
        int mockTimeLimit = 200;

        Game mockGame = new Game(
                mockGameId,
                mockRoomId,
                mockQuestionCount,
                GameStatus.READY_TO_START,
                mockStartDateTime,
                mockTimeLimit
        );

        when(mockJdbcOperations.queryForObject(
                anyString(),
                any(RowMapper.class),
                anyString())
        ).thenReturn(mockGame);

        databaseGameRepository.getGameById(mockGameId);

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq("SELECT * from game WHERE id = ?"),
                any(RowMapper.class),
                anyString()
        );
    }

    @Test
    public void getGameById_same() {
        String mockGameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        String mockRoomId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        int mockQuestionCount = 4;
        OffsetDateTime mockStartDateTime = OffsetDateTime.now();
        int mockTimeLimit = 200;

        Game mockGame = new Game(
                mockGameId,
                mockRoomId,
                mockQuestionCount,
                GameStatus.READY_TO_START,
                mockStartDateTime,
                mockTimeLimit
        );

        when(mockJdbcOperations.queryForObject(
                anyString(),
                any(RowMapper.class),
                anyString())
        ).thenReturn(mockGame);

        Game actualGame = databaseGameRepository.getGameById(mockGameId);

        assertSame(mockGame, actualGame);
    }

    @Test
    public void getGameById_throwsException() {
        String mockGameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";

        doThrow(new DataAccessException("Database error") {})
                .when(mockJdbcOperations)
                .queryForObject(
                        anyString(),
                        any(RowMapper.class),
                        anyString()
                );

        assertThrows(DataAccessException.class, () -> {
            databaseGameRepository.getGameById(mockGameId);
        });
    }

    @Test
    public void getGameByRoomId_calledOnce() {
        String mockGameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        String mockRoomId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        int mockQuestionCount = 4;
        OffsetDateTime mockStartDateTime = OffsetDateTime.now();
        int mockTimeLimit = 200;


        Game mockGame = new Game(
                mockGameId,
                mockRoomId,
                mockQuestionCount,
                GameStatus.READY_TO_START,
                mockStartDateTime,
                mockTimeLimit
        );

        when(mockJdbcOperations.queryForObject(
                anyString(),
                any(RowMapper.class),
                anyString())
        ).thenReturn(mockGame);

        databaseGameRepository.getGameByRoomId(mockRoomId);

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq("SELECT * from game WHERE room_id = ?"),
                any(RowMapper.class),
                eq(mockRoomId)
        );
    }

    @Test
    public void getGameByRoomId_same() {
        String mockGameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        String mockRoomId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        int mockQuestionCount = 4;
        OffsetDateTime mockStartDateTime = OffsetDateTime.now();
        int mockTimeLimit = 200;

        Game mockGame = new Game(
                mockGameId,
                mockRoomId,
                mockQuestionCount,
                GameStatus.READY_TO_START,
                mockStartDateTime,
                mockTimeLimit
        );

        when(mockJdbcOperations.queryForObject(
                anyString(),
                any(RowMapper.class),
                anyString())
        ).thenReturn(mockGame);

        Game actualGame = databaseGameRepository.getGameByRoomId(mockRoomId);

        assertSame(mockGame, actualGame);
    }

    @Test
    public void getGameByRoomId_returnNull() {
        String mockRoomId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";

        doThrow(new EmptyResultDataAccessException(1))
                .when(mockJdbcOperations)
                .queryForObject(
                        anyString(),
                        any(RowMapper.class),
                        anyString()
                );

        Game actualGame = databaseGameRepository.getGameByRoomId(mockRoomId);

        assertEquals(null, actualGame);
    }

    @Test
    public void changeGameScore_updatesSuccessfully() {
        String gameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        String mockPlayerId = "1d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        int newScore = 100;

        when(mockJdbcOperations.update(
                eq("UPDATE game_user SET score = ? WHERE game_id = ? AND user_id = ?"),
                eq(newScore),
                eq(gameId),
                eq(mockPlayerId)
        )).thenReturn(1);

        databaseGameRepository.changePlayerScore(gameId, mockPlayerId, newScore);

        verify(mockJdbcOperations, times(1)).update(
                eq("UPDATE game_user SET score = ? WHERE game_id = ? AND user_id = ?"),
                eq(newScore),
                eq(gameId),
                eq(mockPlayerId)
        );
    }

    @Test
    public void changeGameScore_gameNotExits() {
        String gameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        String mockPlayerId = "1d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        int newScore = 100;

        when(mockJdbcOperations.update(
                eq("UPDATE game_user SET score = ? WHERE game_id = ? AND user_id = ?"),
                eq(newScore),
                eq(gameId)
        )).thenReturn(0);

        databaseGameRepository.changePlayerScore(gameId, mockPlayerId, newScore);

        int result = mockJdbcOperations.update(
                "UPDATE game_user SET score = ? WHERE game_id = ? AND user_id = ?",
                newScore,
                gameId
        );

        assertEquals(0, result);
    }

    @Test
    public void changeGameStatus_updatesSuccessfully() {
        String gameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        String newStatus = GameStatus.FINISHED;

        when(mockJdbcOperations.update(
                eq("UPDATE game SET status = ? WHERE id = ?"),
                eq(newStatus),
                eq(gameId)
        )).thenReturn(1);

        databaseGameRepository.changeGameStatus(gameId, newStatus);

        verify(mockJdbcOperations, times(1)).update(
                eq("UPDATE game SET status = ? WHERE id = ?"),
                eq(newStatus),
                eq(gameId)
        );
    }

    @Test
    public void changeGameStatus_gameNotExits() {
        String gameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        String newStatus = GameStatus.FINISHED;

        when(mockJdbcOperations.update(
                eq("UPDATE game SET status = ? WHERE id = ?"),
                eq(newStatus),
                eq(gameId)
        )).thenReturn(0);

        databaseGameRepository.changeGameStatus(gameId, newStatus);

        int result = mockJdbcOperations.update(
                "UPDATE game SET status = ? WHERE id = ?",
                newStatus,
                gameId
        );

        assertEquals(0, result);
    }

    @Test
    public void deleteGame_deletedSuccessfully() {
        String gameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";

        when(mockJdbcOperations.update(
                eq("DELETE FROM game WHERE id = ?"),
                eq(gameId)
        )).thenReturn(1);

        databaseGameRepository.deleteGame(gameId);

        verify(mockJdbcOperations, times(1)).update(
                eq("DELETE FROM game WHERE id = ?"),
                eq(gameId)
        );
    }

    @Test
    public void deleteGame_gameNotExits() {
        String gameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";

        when(mockJdbcOperations.update(
                eq("DELETE FROM game WHERE id = ?"),
                eq(gameId)
        )).thenReturn(0);

        databaseGameRepository.deleteGame(gameId);

        int result = mockJdbcOperations.update(
                "DELETE FROM game WHERE id = ?",
                gameId
        );

        assertEquals(0, result);
    }

    @Test
    public void createGame_calledOnce() {
        String mockRoomId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        int mockQuestionCount = 4;
        String mockGameStatus = GameStatus.READY_TO_START;
        int mockTimeLimit = 120;

        List<Map<String, Object>> mockRoomCheckResult = new ArrayList<>();
        mockRoomCheckResult.add(Collections.singletonMap("1", 1));

        String sqlSelect = "SELECT 1 FROM room WHERE id = ?";
        when(mockJdbcOperations.queryForList(sqlSelect, mockRoomId)).thenReturn(mockRoomCheckResult);

        String sqlUpdate = "INSERT INTO game " +
                "(id, room_id, question_count, status, start_date_time, time_limit)" +
                " VALUES (?, ?, ?, ?, ?, ?)";
        when(mockJdbcOperations.update(
                eq(sqlUpdate),
                anyString(),
                eq(mockRoomId),
                eq(mockQuestionCount),
                eq(mockGameStatus),
                any(OffsetDateTime.class),
                eq(mockTimeLimit)
        )).thenReturn(1);

        databaseGameRepository.createGame(mockRoomId, mockQuestionCount);

        verify(mockJdbcOperations, times(1)).update(
                eq(sqlUpdate),
                anyString(),
                eq(mockRoomId),
                eq(mockQuestionCount),
                eq(mockGameStatus),
                any(OffsetDateTime.class),
                eq(mockTimeLimit)
        );
    }

    @Test
    public void createGame_createdSuccessfully() {
        String mockRoomId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        int mockQuestionCount = 4;
        String mockGameStatus = GameStatus.READY_TO_START;
        int mockTimeLimit = 120;

        List<Map<String, Object>> mockRoomCheckResult = new ArrayList<>();
        mockRoomCheckResult.add(Collections.singletonMap("1", 1));

        String sqlSelect = "SELECT 1 FROM room WHERE id = ?";
        when(mockJdbcOperations.queryForList(sqlSelect, mockRoomId)).thenReturn(mockRoomCheckResult);

        String sqlUpdate = "INSERT INTO game " +
                "(id, room_id, question_count, status, start_date_time, time_limit)" +
                " VALUES (?, ?, ?, ?, ?, ?)";
        when(mockJdbcOperations.update(
                eq(sqlUpdate),
                anyString(),
                eq(mockRoomId),
                eq(mockQuestionCount),
                eq(mockGameStatus),
                any(OffsetDateTime.class),
                eq(mockTimeLimit)
        )).thenReturn(1);

        databaseGameRepository.createGame(mockRoomId, mockQuestionCount);

        verify(mockJdbcOperations).queryForList(
                eq(sqlSelect),
                eq(mockRoomId)
        );

        verify(mockJdbcOperations).update(
                eq(sqlUpdate),
                anyString(),
                eq(mockRoomId),
                eq(mockQuestionCount),
                eq(mockGameStatus),
                any(OffsetDateTime.class),
                eq(mockTimeLimit)
        );
    }

    @Test
    public void createGame_roomNotExits() {
        String mockRoomId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        String mockPlayerId = "2d2hgd13-41ab-46a5-8e77-aec1b151b19d";
        int mockQuestionCount = 4;


        String sql = "SELECT 1 FROM room WHERE id = ?";
        when(mockJdbcOperations.queryForList(sql, mockRoomId)).thenReturn(Collections.emptyList());

        assertThrows(RoomNotFoundException.class, () -> {
            databaseGameRepository.createGame(mockRoomId, mockQuestionCount);
        });

        verify(mockJdbcOperations, never()).update(anyString(), Optional.ofNullable(any()));
    }

    @Test
    public void fillGameWithQuestions_calledUpdateForEachQuestion() {
        String mockGameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        List<Question> mockQuestions = new ArrayList<>();
        int questionCount = 4;

        for (int i = 0; i < questionCount; i++) {
            Question question = new Question(
                    UUID.randomUUID().toString(),
                    "",
                    new ArrayList<Answer>(),
                    "",
                    1
            );
            mockQuestions.add(question);
        }

        when(mockJdbcOperations.update(anyString(), any(), any(), any())).thenReturn(1);

        databaseGameRepository.fillGameWithQuestions(mockGameId, mockQuestions);

        String sql = "INSERT INTO game_question (game_id, question_id, question_number) VALUES (?, ?, ?)";

        for (int i = 0;  i < questionCount; i++) {
            verify(mockJdbcOperations, times(1)).update(
                eq(sql),
                eq(mockGameId),
                eq(mockQuestions.get(i).getQuestionId()),
                eq(i+1)
            );
        }
    }

    @Test
    public void fillGameWithQuestions_calledCorrectTimes() {
        String mockGameId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        List<Question> mockQuestions = new ArrayList<>();
        int questionCount = 4;

        for (int i = 0; i < questionCount; i++) {
            Question question = new Question(
                    UUID.randomUUID().toString(),
                    "",
                    new ArrayList<Answer>(),
                    "",
                    1
            );
            mockQuestions.add(question);
        }

        when(mockJdbcOperations.update(anyString(), any(), any(), any())).thenReturn(1);

        databaseGameRepository.fillGameWithQuestions(mockGameId, mockQuestions);

        String sql = "INSERT INTO game_question (game_id, question_id, question_number) VALUES (?, ?, ?)";

        verify(mockJdbcOperations, times(questionCount)).update(
                eq(sql),
                anyString(),
                anyString(),
                anyInt()
        );
    }
}
