package it.sevenbits.sevenquizzes.core.repository.question;

import it.sevenbits.sevenquizzes.core.model.Answer;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.answer.DatabaseAnswerRepository;
import it.sevenbits.sevenquizzes.core.repository.answer.IAnswerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class DatabaseQuestionRepositoryTest {
    private IQuestionRepository questionRepository;
    private IAnswerRepository mockAnswerRepository;
    private JdbcOperations mockJdbcOperations;

    @BeforeEach
    public void setup() {
        mockJdbcOperations = mock(JdbcOperations.class);
        mockAnswerRepository = mock(IAnswerRepository.class);
        questionRepository = new DatabaseQuestionRepository(mockJdbcOperations, mockAnswerRepository);
    }

    @Test
    public void getQuestionCount_calledOnce() {
        String sql = "SELECT COUNT(*) AS count FROM question";
        int mockCount = 4;

        when(mockJdbcOperations.queryForObject(
                eq(sql),
                eq(Integer.class)
        )).thenReturn(mockCount);

        questionRepository.getQuestionCount();

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq(sql),
                eq(Integer.class)
        );
    }

    @Test
    public void getQuestionCount_equals() {
        String sql = "SELECT COUNT(*) AS count FROM question";
        int mockCount = 4;

        when(mockJdbcOperations.queryForObject(
                eq(sql),
                eq(Integer.class)
        )).thenReturn(mockCount);

        int actualCount = questionRepository.getQuestionCount();

        assertEquals(mockCount, actualCount);
    }

    @Test
    public void getQuestionCount_returnZero() {
        String sql = "SELECT COUNT(*) AS count FROM question";

        when(mockJdbcOperations.queryForObject(
                eq(sql),
                eq(Integer.class)
        )).thenReturn(null);

        int actualCount = questionRepository.getQuestionCount();

        assertEquals(0, actualCount);
    }

    @Test
    public void pickRandomQuestions_returnsEmptyList() {
        when(mockJdbcOperations.queryForObject(
                eq("SELECT COUNT(*) AS count FROM question"),
                eq(Integer.class)
        )).thenReturn(null);

        List<Question> actualList = questionRepository.pickRandomQuestions(1);

        assertEquals(Collections.emptyList(), actualList);
    }

    @Test
    public void pickRandomQuestions_calledOnce() {
        int mockQuestionsCount = 4;
        int questionAmount = 4;

        List<Question> mockQuestionList = new ArrayList<>(questionAmount);
        for (int i = 0; i < questionAmount; i++) {
            Question question = new Question(
                    UUID.randomUUID().toString(),
                    "",
                    new ArrayList<Answer>(),
                    "",
                    1
            );
            mockQuestionList.add(question);
        }

        when(mockJdbcOperations.queryForObject(
                eq("SELECT COUNT(*) AS count FROM question"),
                eq(Integer.class)
        )).thenReturn(mockQuestionsCount);

        for (int i = 0; i < questionAmount; i++) {
            when(mockJdbcOperations.queryForObject(
                    eq("SELECT id, text, correct_answer_id, score from question WHERE serial_id = ?"),
                    any(RowMapper.class),
                    eq(i)
            )).thenReturn(mockQuestionList.get(i));
        }

        questionRepository.pickRandomQuestions(questionAmount);

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq("SELECT COUNT(*) AS count FROM question"),
                eq(Integer.class)
        );

        verify(mockJdbcOperations, times(questionAmount)).queryForObject(
                eq("SELECT id, text, correct_answer_id, score from question WHERE serial_id = ?"),
                any(RowMapper.class),
                anyInt()
        );
    }

    @Test
    public void pickRandomQuestions_returnsRequestedAmount() {
        int mockQuestionsCount = 4;
        int questionAmount = 4;

        List<Question> mockQuestionList = new ArrayList<>(questionAmount);
        for (int i = 0; i < questionAmount; i++) {
            Question question = new Question(
                    UUID.randomUUID().toString(),
                    "",
                    new ArrayList<Answer>(),
                    "",
                    1
            );
            mockQuestionList.add(question);
        }

        when(mockJdbcOperations.queryForObject(
                eq("SELECT COUNT(*) AS count FROM question"),
                eq(Integer.class)
        )).thenReturn(mockQuestionsCount);

        for (int i = 1; i <= questionAmount; i++) {
            when(mockJdbcOperations.queryForObject(
                    eq("SELECT id, text, correct_answer_id, score from question WHERE serial_id = ?"),
                    any(RowMapper.class),
                    eq(i - 1)
            )).thenReturn(mockQuestionList.get(i - 1));
        }

        List<Question> actualList = questionRepository.pickRandomQuestions(questionAmount);

        assertEquals(questionAmount, actualList.size());
    }

    @Test
    public void getQuestionById_calledOnce() throws Exception {
        String mockQuestionId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        List<Answer> mockAnswerList = new ArrayList<>();
        Question mockQuestion = new Question(
                mockQuestionId,
                "",
                mockAnswerList,
                "",
                1
        );

        when(mockAnswerRepository.getAnswerListByQuestionId(mockQuestionId)).thenReturn(mockAnswerList);

        String sql = "SELECT id, text, correct_answer_id, score from question WHERE id = ?";
        when(mockJdbcOperations.queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockQuestionId)
        )).thenReturn(mockQuestion);

        questionRepository.getQuestionById(mockQuestionId);

        verify(mockAnswerRepository, times(1)).getAnswerListByQuestionId(mockQuestionId);
        verify(mockJdbcOperations, times(1)).queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockQuestionId)
        );
    }

    @Test
    public void getQuestionById_equals() throws Exception {
        String mockQuestionId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        List<Answer> mockAnswerList = new ArrayList<>();
        Question mockQuestion = new Question(
                mockQuestionId,
                "",
                mockAnswerList,
                "",
                1
        );

        when(mockAnswerRepository.getAnswerListByQuestionId(mockQuestionId)).thenReturn(mockAnswerList);

        String sql = "SELECT id, text, correct_answer_id, score from question WHERE id = ?";
        when(mockJdbcOperations.queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockQuestionId)
        )).thenReturn(mockQuestion);

        Question actualQuestion = questionRepository.getQuestionById(mockQuestionId);

        assertEquals(mockQuestion, actualQuestion);
    }

    @Test
    public void getQuestionById_throwsException() throws Exception {
        String mockQuestionId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        List<Answer> mockAnswerList = new ArrayList<>();
        Question mockQuestion = new Question(
                mockQuestionId,
                "",
                mockAnswerList,
                "",
                1
        );

        doThrow(new SQLException() {})
                .when(mockAnswerRepository)
                .getAnswerListByQuestionId(mockQuestionId);

        String sql = "SELECT id, text, correct_answer_id, score from question WHERE id = ?";
        when(mockJdbcOperations.queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockQuestionId)
        )).thenReturn(mockQuestion);


        assertThrows(SQLException.class, () -> {
            questionRepository.getQuestionById(mockQuestionId);
        });
    }

    @Test
    public void getQuestionByNumber_calledOnce() {
        int mockQuestionNumber = 1;
        Question mockQuestion = new Question(
                UUID.randomUUID().toString(),
                "",
                new ArrayList<Answer>(),
                "",
                1
        );
        String sql = "SELECT id, text, correct_answer_id, score from question WHERE serial_id = ?";

        when(mockJdbcOperations.queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockQuestionNumber)
        )).thenReturn(mockQuestion);

        questionRepository.getQuestionByNumber(mockQuestionNumber);

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockQuestionNumber)
        );
    }

    @Test
    public void getQuestionByNumber_equals() {
        int mockQuestionNumber = 1;
        Question mockQuestion = new Question(
                UUID.randomUUID().toString(),
                "",
                new ArrayList<Answer>(),
                "",
                1
        );
        String sql = "SELECT id, text, correct_answer_id, score from question WHERE serial_id = ?";

        when(mockJdbcOperations.queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockQuestionNumber)
        )).thenReturn(mockQuestion);

        Question actualQuestion = questionRepository.getQuestionByNumber(mockQuestionNumber);

        assertEquals(mockQuestion, actualQuestion);
    }

    @Test
    public void getFirstGameQuestion_calledOnce() throws SQLException {
        String mockGameId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";

        Question mockQuestion = new Question(
                UUID.randomUUID().toString(),
                "",
                new ArrayList<Answer>(),
                "",
                1
        );

        String sql = "SELECT q.* FROM question q " +
                "JOIN game_question gq ON q.id = gq.question_id " +
                "WHERE gq.game_id = ? " +
                "ORDER BY gq.question_number " +
                "LIMIT 1;";

        when(mockJdbcOperations.queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockGameId)
        )).thenReturn(mockQuestion);

        questionRepository.getFirstGameQuestion(mockGameId);

        verify(mockJdbcOperations, times(1)).queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockGameId)
        );
    }

    @Test
    public void getFirstGameQuestion_equals() throws SQLException {
        String mockGameId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";

        Question mockQuestion = new Question(
                UUID.randomUUID().toString(),
                "",
                new ArrayList<Answer>(),
                "",
                1
        );

        String sql = "SELECT q.* FROM question q " +
                "JOIN game_question gq ON q.id = gq.question_id " +
                "WHERE gq.game_id = ? " +
                "ORDER BY gq.question_number " +
                "LIMIT 1;";

        when(mockJdbcOperations.queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockGameId)
        )).thenReturn(mockQuestion);

        Question actualQeustion = questionRepository.getFirstGameQuestion(mockGameId);

        assertEquals(mockQuestion, actualQeustion);
    }

    @Test
    public void getFirstGameQuestion_throwsException() {
        String mockGameId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";

        Question mockQuestion = new Question(
                UUID.randomUUID().toString(),
                "",
                new ArrayList<Answer>(),
                "",
                1
        );

        String sql = "SELECT q.* FROM question q " +
                "JOIN game_question gq ON q.id = gq.question_id " +
                "WHERE gq.game_id = ? " +
                "ORDER BY gq.question_number " +
                "LIMIT 1;";

        doThrow(new DataAccessException("Database error") {}).when(mockJdbcOperations).queryForObject(
                eq(sql),
                any(RowMapper.class),
                eq(mockGameId)
        );

        assertThrows(DataAccessException.class, () -> {
            questionRepository.getFirstGameQuestion(mockGameId);
        });
    }

    @Test
    public void getNextGameQuestionId_calledOnce() throws SQLException {
        String mockGameId = "2f1ggd23-41ab-46a5-8e77-aec1b151b19d";
        String mockCurrentQuestionId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        String mockNextGameQuestionId = "4g5sgh15-41ab-46a5-8e77-aec1b151b19d";

        List<String> mockQueryResults = new ArrayList<>();
        mockQueryResults.add(mockNextGameQuestionId);

        when(mockJdbcOperations.query(
                anyString(),
                any(RowMapper.class),
                anyString(),
                anyString(),
                anyString()
        )).thenReturn(mockQueryResults);

        questionRepository.getNextGameQuestionId(mockGameId, mockCurrentQuestionId);

        verify(mockJdbcOperations, times(1)).query(
                anyString(),
                any(RowMapper.class),
                anyString(),
                anyString(),
                anyString()
        );
    }

    @Test
    public void getNextGameQuestionId_equals() throws SQLException {
        String mockGameId = "2f1ggd23-41ab-46a5-8e77-aec1b151b19d";
        String mockCurrentQuestionId = "7s2vgd23-41ab-46a5-8e77-aec1b151b19d";
        String mockNextGameQuestionId = "4g5sgh15-41ab-46a5-8e77-aec1b151b19d";

        List<String> mockQueryResults = new ArrayList<>();
        mockQueryResults.add(mockNextGameQuestionId);

        when(mockJdbcOperations.query(
                anyString(),
                any(RowMapper.class),
                anyString(),
                anyString(),
                anyString()
        )).thenReturn(mockQueryResults);

        String actualNextQuestionId = questionRepository.getNextGameQuestionId(mockGameId, mockCurrentQuestionId);

        assertEquals(mockNextGameQuestionId, actualNextQuestionId);
    }
}
