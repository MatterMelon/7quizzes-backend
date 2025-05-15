package it.sevenbits.sevenquizzes.core.repository.answer;

import it.sevenbits.sevenquizzes.core.model.Answer;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Simple realisation of the Answer repository
 */
public class SimpleAnswerRepository implements IAnswerRepository {
    private final Map<String, Answer> answers = new HashMap<>();


    @Override
    public List<Answer> getAnswerListByQuestionId(final String questionId) throws SQLException {
        return List.of();
    }
}
