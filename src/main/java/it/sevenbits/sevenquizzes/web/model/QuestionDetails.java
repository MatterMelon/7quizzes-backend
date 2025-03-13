package it.sevenbits.sevenquizzes.web.model;

import it.sevenbits.sevenquizzes.core.model.Answer;

import java.util.List;

/**
 * A model for a question details request
 */
public class QuestionDetails {
    private final String questionId;
    private final String questionText;
    private final List<Answer> answersList;

    /**
     * Default constructor
     * @param id question id
     * @param questionText the text of the question
     * @param answersList the list of the question answers
     */
    public QuestionDetails(final String id, final String questionText, final  List<Answer> answersList) {
        this.questionId = id;
        this.questionText = questionText;
        this.answersList = answersList;
    }

    public String getQuestionId() {
        return questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<Answer> getAnswersList() {
        return answersList;
    }
}
