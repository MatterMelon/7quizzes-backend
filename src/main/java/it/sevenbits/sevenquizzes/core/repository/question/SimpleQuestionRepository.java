package it.sevenbits.sevenquizzes.core.repository.question;

import it.sevenbits.sevenquizzes.core.model.Answer;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.answer.IAnswerRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/**
 * Simple realisation of the question repository
 */
public class SimpleQuestionRepository implements IQuestionRepository {
    private final Map<String, Question> questions = new LinkedHashMap<>();
    private final int questionCount = 10;
    private final int answerCount = 4;

    /**
     * Default constructor
     * @param answerRepository answer repository bean
     */
    public SimpleQuestionRepository(final IAnswerRepository answerRepository) throws Exception {
        Random rand = new Random();
        for (int i = 0; i < questionCount; i++) {
            String questionId = getNextId();
            String questionText = "Question " + (i + 1);
            List<Answer> answerList = new ArrayList<>();

            for (int j = 0; j < answerCount; j++) {
                Answer answer = answerRepository.createAnswer("Answer " + (j + 1), questionId);
                answerList.add(answer);
            }

            int correctAnswerIndex = rand.nextInt(answerList.size());
            Answer correctAnswer = answerList.get(correctAnswerIndex);
            String correctAnswerId = correctAnswer.getAnswerId();

            questions.put(questionId, new Question(questionId, questionText, answerList, correctAnswerId, 1));
        }
    }

    private String getNextId() {
        return UUID.randomUUID().toString();
    }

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
