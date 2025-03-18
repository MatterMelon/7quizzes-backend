package it.sevenbits.sevenquizzes.core.repository.answer;

import it.sevenbits.sevenquizzes.core.model.Answer;

import java.util.List;

/**
 * Answer repository
 */
public interface IAnswerRepository {
    /**
     * Returns a list of answer for a certain question
     * @param questionId question od
     * @return answer list
     * @throws Exception sql exception
     */
    List<Answer> getAnswerListByQuestionId(String questionId) throws Exception;
}
