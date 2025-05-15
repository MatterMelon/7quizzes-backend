package it.sevenbits.sevenquizzes.core.repository.answer;

import it.sevenbits.sevenquizzes.core.model.Answer;
import org.springframework.jdbc.core.JdbcOperations;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

/**
 *
 */
public class DatabaseAnswerRepository implements IAnswerRepository {
    private JdbcOperations jdbcOperations;

    /**
     * Default constructor
     * @param jdbcOperations jdbcOperations
     */
    public DatabaseAnswerRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    /**
     * returns a list of answers of the certain question
     * @param questionId question od
     * @return answer list
     * @throws SQLException e
     */
    public List<Answer> getAnswerListByQuestionId(final String questionId) throws SQLException {
        List<Answer> answerList = jdbcOperations.query(
                "SELECT * from answer WHERE question_id = ?",
                (resultSet, i) -> {
                    String id = resultSet.getString("id");
                    String text = resultSet.getString("text");
                    return new Answer(id, text, questionId);
                }, questionId);
        Collections.shuffle(answerList);
        return answerList;
    }
}
