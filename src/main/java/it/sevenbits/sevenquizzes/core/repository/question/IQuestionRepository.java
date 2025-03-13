package it.sevenbits.sevenquizzes.core.repository.question;

import it.sevenbits.sevenquizzes.core.model.Question;

/**
 * Question repositroy
 */
public interface IQuestionRepository {
    /**
     * Returns a question by its id
     * @param id question id
     * @return question
     */
    Question getQuestionById(String id);

    /**
     * Returns the first question from the repository
     * @return first question
     */
    Question getFirstQuestion();

    /**
     * Returns an id of the next question
     * @param currentQuestionId id of the current question
     * @return next question id
     */
    String getNextQuestionId(String currentQuestionId);
}
