package it.sevenbits.sevenquizzes.core.repository.answer;

import it.sevenbits.sevenquizzes.core.model.Answer;

import java.sql.SQLException;
import java.util.List;

/**
 * Answer repository
 */
public interface IAnswerRepository {
    /**
     * Returns a list of answer for a certain question
     * @param questionId question od
     * @return answer list
     * @throws SQLException sql exception
     */
    List<Answer> getAnswerListByQuestionId(String questionId) throws SQLException;
}
