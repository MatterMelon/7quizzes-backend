package it.sevenbits.sevenquizzes.core.repository.answer;

import it.sevenbits.sevenquizzes.core.model.Answer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

public class DatabaseAnswerRepository implements IAnswerRepository {
    private String getNextId() {
        return UUID.randomUUID().toString();
    }

    private Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost/sevenquizzes";
        String username = "dev";
        String password = "dev";

        return DriverManager.getConnection(url, username, password);
    }

    @Override
    public Answer createAnswer(final String text, final String questionId) throws SQLException {
        String newAnswerId = getNextId();

        Connection connection = getConnection();

        String sql = "INSERT INTO answer (id, text, question_id) VALUES (?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, newAnswerId);
        statement.setString(2, text);
        statement.setString(3, questionId);
        statement.execute();
        statement.close();

        connection.close();

        return new Answer(newAnswerId, text, questionId);
    }
}
