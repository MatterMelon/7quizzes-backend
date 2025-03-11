package it.sevenbits.sevenquizzes.core.repository.answer;

import it.sevenbits.sevenquizzes.core.model.Answer;

/**
 * Answer repository
 */
public interface IAnswerRepository {
    /**
     * Creates an answer. Used in question creation process.
     * @param text answer text
     * @return new answer
     */
    Answer createAnswer(String text, String questionId) throws Exception;
}
