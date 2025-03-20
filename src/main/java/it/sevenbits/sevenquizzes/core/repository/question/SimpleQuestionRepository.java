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
    public Question getQuestionById(final String id) {
        return questions.get(id);
    }

    @Override
    public Question getFirstQuestion() {
        return questions.entrySet().iterator().next().getValue();
    }

    @Override
    public String getNextQuestionId(final String currentQuestionId) {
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
}
