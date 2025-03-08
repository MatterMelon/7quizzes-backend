package it.sevenbits.sevenquizzes.web.model;

import it.sevenbits.sevenquizzes.core.model.Answer;

import java.util.List;

public class QuestionDetails {
    private String questionId;
    private String questionText;
    private List<Answer> answersList;

    public QuestionDetails(String id, String questionText, List<Answer> answersList) {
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
