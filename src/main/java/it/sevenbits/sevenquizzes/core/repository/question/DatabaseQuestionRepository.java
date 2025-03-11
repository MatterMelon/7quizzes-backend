package it.sevenbits.sevenquizzes.core.repository.question;

import it.sevenbits.sevenquizzes.core.model.Answer;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.answer.IAnswerRepository;

import java.sql.*;
import java.util.*;

public class DatabaseQuestionRepository implements IQuestionRepository {
    private final int questionCount = 10;
    private final int answerCount = 4;

//    public DatabaseQuestionRepository(final IAnswerRepository answerRepository) throws Exception {
//        Random rand = new Random();
//
//        Connection connection = getConnection();
//        String sql = "INSERT INTO question (uid, text, correct_answer_id, score) VALUES (?, ?, ?, ?)";
//
//
//        for (int i = 0; i < questionCount; i++) {
//            String questionId = getNextId();
//            String questionText = "Question " + (i + 1);
//            List<Answer> answerList = new ArrayList<>();
//
//            for (int j = 0; j < answerCount; j++) {
//                Answer answer = answerRepository.createAnswer("Answer " + (j + 1), questionId);
//                answerList.add(answer);
//            }
//
//            int correctAnswerIndex = rand.nextInt(answerList.size());
//            Answer correctAnswer = answerList.get(correctAnswerIndex);
//            String correctAnswerId = correctAnswer.getAnswerId();
//
//            PreparedStatement statement = connection.prepareStatement(sql);
//            statement.setString(1, questionId);
//            statement.setString(2, questionText);
//            statement.setString(3, correctAnswerId);
//            statement.setInt(4, 1);
//            statement.execute();
//            statement.close();
//        }
//        connection.close();
//    }

    private String getNextId() {
        return UUID.randomUUID().toString();
    }

    private Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost/sevenquizzes";
        String username = "dev";
        String password = "dev";

        return DriverManager.getConnection(url, username, password);
    }

    private List<Answer> getAnswerListByQuestionId(final String questionId) throws SQLException {
        List<Answer> answerList = new LinkedList<>();

        Connection connection = getConnection();

        String sql = "SELECT * from answer WHERE question_id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, questionId);
        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            Answer answer = new Answer(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3)
            );
            answerList.add(answer);
        }

        resultSet.close();
        connection.close();

        return answerList;
    }

    @Override
    public Question getQuestionById(final String id) throws SQLException {
        Connection connection = getConnection();

        String sql = "SELECT uid, text, correct_answer_id, score from question WHERE uid = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, id);
        ResultSet resultSet = statement.executeQuery();

        if (!resultSet.next()) {
            return null;
        }

        List<Answer> answerList = getAnswerListByQuestionId(id);

        Question question = new Question(
                resultSet.getString(1),
                resultSet.getString(2),
                answerList,
                resultSet.getString(3),
                resultSet.getInt(4)
        );

        statement.close();
        connection.close();

        return question;
    }

    @Override
    public Question getFirstQuestion() throws SQLException {
        Connection connection = getConnection();

        Statement statement = connection.createStatement();
        String sql = "SELECT uid, text, correct_answer_id, score FROM question WHERE id = 1";
        ResultSet resultSet = statement.executeQuery(sql);

        if (!resultSet.next()) {
            return null;
        }

        String questionId = resultSet.getString(1);
        List<Answer> answerList = getAnswerListByQuestionId(questionId);

        Question question = new Question(
                questionId,
                resultSet.getString(2),
                answerList,
                resultSet.getString(3),
                resultSet.getInt(4)
        );

        statement.close();
        connection.close();

        return question;
    }

    @Override
    public String getNextQuestionId(final String currentQuestionId) throws SQLException {
        Connection connection = getConnection();

        String sql = "SELECT * FROM question WHERE id > (SELECT id FROM question WHERE uid=?) ORDER BY id ASC LIMIT 1";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, currentQuestionId);
        ResultSet resultSet = statement.executeQuery();

        if (!resultSet.next()) {
            return null;
        }

        return resultSet.getString(1);
    }
}
