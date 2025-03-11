package it.sevenbits.sevenquizzes.core.repository.answer;

import it.sevenbits.sevenquizzes.core.model.Answer;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Simple realisation of the Answer repository
 */
public class SimpleAnswerRepository implements IAnswerRepository {
    private final Map<String, Answer> answers = new HashMap<>();

    private String getNextId() {
        return UUID.randomUUID().toString();
    }

    @Override
    public Answer createAnswer(final String text, final String questionId) {
        String id = getNextId();
        Answer newAnswer = new Answer(id, text, questionId);
        answers.put(id, newAnswer);
        return newAnswer;
    }
}
