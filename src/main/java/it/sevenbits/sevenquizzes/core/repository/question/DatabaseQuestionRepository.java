package it.sevenbits.sevenquizzes.core.repository.question;

import it.sevenbits.sevenquizzes.core.model.Answer;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.answer.IAnswerRepository;
import org.springframework.jdbc.core.JdbcOperations;

import java.sql.SQLException;
import java.util.List;

/**
 * Database implementation of the question repo
 */
public class DatabaseQuestionRepository implements IQuestionRepository {
    private JdbcOperations jdbcOperations;
    private IAnswerRepository answerRepository;

    /**
     * Default constructor
     * @param jdbcOperations jdbcOperations
     * @param answerRepository answerRepository
     */
    public DatabaseQuestionRepository(final JdbcOperations jdbcOperations, final IAnswerRepository answerRepository) {
        this.jdbcOperations = jdbcOperations;
        this.answerRepository = answerRepository;
    }

    @Override
    public Question getQuestionById(final String id) throws Exception {
        List<Answer> answerList = answerRepository.getAnswerListByQuestionId(id);
        return jdbcOperations.queryForObject(
                "SELECT uid, text, correct_answer_id, score from question WHERE uid = ?",
                (resultSet, i) -> {
                    String uid = resultSet.getString("uid");
                    String text = resultSet.getString("text");
                    String correctAnswerId = resultSet.getString("correct_answer_id");
                    int score = resultSet.getInt("score");
                    return new Question(
                            uid,
                            text,
                            answerList,
                            correctAnswerId,
                            score
                    );
                },
                id);
    }

    @Override
    public Question getFirstQuestion() throws SQLException {
        return jdbcOperations.queryForObject(
                "SELECT uid, text, correct_answer_id, score FROM question WHERE id = 1",
                (resultSet, i) -> {
                    String uid = resultSet.getString("uid");
                    String text = resultSet.getString("text");
                    List<Answer> answerList;
                    try {
                        answerList = answerRepository.getAnswerListByQuestionId(uid);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    String correctAnswerId = resultSet.getString("correct_answer_id");
                    int score = resultSet.getInt("score");
                    return new Question(
                            uid,
                            text,
                            answerList,
                            correctAnswerId,
                            score
                    );
                });
    }

    @Override
    public String getNextQuestionId(final String currentQuestionId) throws SQLException {
        return jdbcOperations.queryForObject(
                "SELECT * FROM question WHERE id > (SELECT id FROM question WHERE uid=?) ORDER BY id ASC LIMIT 1",
                (resultSet, i) -> {
                    return  resultSet.getString(1);
                },
                currentQuestionId);
    }
}
