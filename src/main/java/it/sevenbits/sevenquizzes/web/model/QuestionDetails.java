package it.sevenbits.sevenquizzes.web.model;

import it.sevenbits.sevenquizzes.core.model.Answer;

import java.util.List;

public class QuestionDetails {
    private String questionId;
    private String questionText;
    private List<Answer> answerList;

    public QuestionDetails(String id, String questionText, List<Answer> answerList) {
        this.questionId = id;
        this.questionText = questionText;
        this.answerList = answerList;
    }

    public String getQuestionId() {
        return questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<Answer> getAnswerList() {
        return answerList;
    }
}
