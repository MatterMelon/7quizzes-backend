package it.sevenbits.sevenquizzes.core.repository.question;

import it.sevenbits.sevenquizzes.core.model.Answer;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.answer.IAnswerRepository;
import org.springframework.jdbc.core.JdbcOperations;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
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
    public int getQuestionCount() {
        Integer count = jdbcOperations.queryForObject(
                "SELECT COUNT(*) AS count FROM question",
                Integer.class
        );

        return count != null ? count : 0;
    }

    @Override
    public List<Question> pickRandomQuestions(final int amount) {
        int questionCount = getQuestionCount();
        if (questionCount == 0) {
            return Collections.emptyList();
        }

        int actualAmount = Math.min(amount, questionCount);
        List<Question> questions = new ArrayList<>(actualAmount);

        List<Integer> allQuestionIndices = new ArrayList<>();
        for (int i = 0; i < questionCount; i++) {
            allQuestionIndices.add(i);
        }

        Collections.shuffle(allQuestionIndices);

        for (int i = 0; i < actualAmount; i++) {
            Question question = getQuestionByNumber(allQuestionIndices.get(i) + 1);
            questions.add(question);
        }

        return questions;
    }

    @Override
    public Question getQuestionById(final String questionId) throws Exception {
        List<Answer> answerList = answerRepository.getAnswerListByQuestionId(questionId);
        return jdbcOperations.queryForObject(
                "SELECT id, text, correct_answer_id, score from question WHERE id = ?",
                (resultSet, i) -> {
                    String id = resultSet.getString("id");
                    String text = resultSet.getString("text");
                    String correctAnswerId = resultSet.getString("correct_answer_id");
                    int score = resultSet.getInt("score");
                    return new Question(
                            id,
                            text,
                            answerList,
                            correctAnswerId,
                            score
                    );
                },
                questionId);
    }

    @Override
    public Question getQuestionByNumber(final int number) {
        return jdbcOperations.queryForObject(
                "SELECT id, text, correct_answer_id, score from question WHERE serial_id = ?",
                (resultSet, i) -> {
                    String id = resultSet.getString("id");
                    String text = resultSet.getString("text");
                    List<Answer> answerList = null;
                    try {
                        answerList = answerRepository.getAnswerListByQuestionId(id);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    String correctAnswerId = resultSet.getString("correct_answer_id");
                    int score = resultSet.getInt("score");
                    return new Question(
                            id,
                            text,
                            answerList,
                            correctAnswerId,
                            score
                    );
                },
                number);
    }

    @Override
    public Question getFirstGameQuestion(final String gameId) throws SQLException {
        String sql = "SELECT q.* FROM question q " +
                "JOIN game_question gq ON q.id = gq.question_id " +
                "WHERE gq.game_id = ? " +
                "ORDER BY gq.question_number " +
                "LIMIT 1;";
        return jdbcOperations.queryForObject(
                sql,
                (resultSet, i) -> {
                    String id = resultSet.getString("id");
                    String text = resultSet.getString("text");
                    List<Answer> answerList;
                    try {
                        answerList = answerRepository.getAnswerListByQuestionId(id);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    String correctAnswerId = resultSet.getString("correct_answer_id");
                    int score = resultSet.getInt("score");
                    return new Question(
                            id,
                            text,
                            answerList,
                            correctAnswerId,
                            score
                    );
                }, gameId);
    }

    @Override
    public String getNextGameQuestionId(final String gameId, final String currentQuestionId) throws SQLException {
        String sql = "SELECT * FROM game_question WHERE game_id = ?"
        + " AND question_number > (SELECT question_number FROM game_question WHERE question_id = ? AND game_id = ?)"
        + " ORDER BY question_number ASC LIMIT 1";

        List<String> results = jdbcOperations.query(
                sql,
                (rs, rowNum) -> rs.getString("question_id"),
                gameId, currentQuestionId, gameId
        );

        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<Question> getQuestionsByGameId(final String gameId) throws Exception {
        String queryQuestionIdsSQL = "SELECT question_id FROM game_question WHERE game_id = ?";
        List<String> questionIds = jdbcOperations.query(queryQuestionIdsSQL,
            (resultSet, i) -> {
                return resultSet.getString("question_id");
             }, gameId
        );

        List<Question> questions = new ArrayList<>();
        for (String questionId : questionIds) {
            Question question = getQuestionById(questionId);
            questions.add(question);
        }

        return questions;
    }
}
