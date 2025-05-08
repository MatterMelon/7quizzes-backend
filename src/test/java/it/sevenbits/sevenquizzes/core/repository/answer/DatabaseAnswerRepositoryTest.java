package it.sevenbits.sevenquizzes.core.repository.answer;

import it.sevenbits.sevenquizzes.core.model.Answer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.RowMapper;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class DatabaseAnswerRepositoryTest {
    private IAnswerRepository databaseAnswerRepository;
    private JdbcOperations mockJdbcOperations;

    @BeforeEach
    public void setup() {
        mockJdbcOperations = mock(JdbcOperations.class);
        databaseAnswerRepository = new DatabaseAnswerRepository(mockJdbcOperations);
    }

    @Test
    public void getAnswerListByQuestionId_calledOnce() throws Exception {
        String questionId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        List<Answer> mockAnswerList = new ArrayList<>();

        when(mockJdbcOperations.query(anyString(), any(RowMapper.class))).thenReturn(mockAnswerList);

        List<Answer> actualAnswerList = databaseAnswerRepository.getAnswerListByQuestionId(questionId);
        verify(mockJdbcOperations, times(1)).query(
                eq("SELECT * from answer WHERE question_id = ?"),
                any(RowMapper.class),
                eq(questionId)
        );

    }

    @Test
    public void getAnswerListByQuestionId_equals() throws SQLException {
        String questionId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";
        List<Answer> mockAnswerList = new ArrayList<>();

        when(mockJdbcOperations.query(anyString(), any(RowMapper.class))).thenReturn(mockAnswerList);

        List<Answer> actualAnswerList = databaseAnswerRepository.getAnswerListByQuestionId(questionId);

        assertEquals(mockAnswerList, actualAnswerList);
    }

    @Test
    public void getAnswerListByQuestionId_throwsException() {
        String questionId = "8d4fdd17-41ab-46a5-8e77-aec1b151b19d";

        doThrow(new DataAccessException("Database error") {})
                .when(mockJdbcOperations)
                .query(
                        anyString(),
                        any(RowMapper.class),
                        anyString()
                );

        assertThrows(DataAccessException.class, () -> {
            databaseAnswerRepository.getAnswerListByQuestionId(questionId);
        });
    }
}
