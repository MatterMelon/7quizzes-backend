package it.sevenbits.sevenquizzes.core.repository.question;

import it.sevenbits.sevenquizzes.core.model.Question;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Simple realisation of the question repository
 */
public class SimpleQuestionRepository implements IQuestionRepository {
    private final Map<String, Question> questions = new LinkedHashMap<>();

    @Override
    public int getQuestionCount() {
        return 0;
    }

    @Override
    public List<Question> pickRandomQuestions(final int amount) {
        return List.of();
    }

    @Override
    public Question getQuestionById(final String questionId) {
        return questions.get(questionId);
    }

    @Override
    public Question getQuestionByNumber(final int number) {
        return null;
    }

    @Override
    public Question getFirstGameQuestion(final String gameId) {
        return questions.entrySet().iterator().next().getValue();
    }

    @Override
    public String getNextGameQuestionId(final String gameId, final String currentQuestionId) {
        if (questions.isEmpty()) {
            return null;
        }

        List<String> keys = new ArrayList<>(questions.keySet());
        int index = keys.indexOf(currentQuestionId);

        if (index == -1 || index + 1 >= keys.size()) {
            return null;
        }

        return questions.get(keys.get(index + 1)).getQuestionId();
    }

    @Override
    public List<Question> getQuestionsByGameId(final String gameId) throws Exception {
        return List.of();
    }
}
