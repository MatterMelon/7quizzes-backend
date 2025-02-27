package it.sevenbits.sevenquizzes.core.model;

import java.util.List;

/**
 * Question model
 */
public class Question {
    private final String id;
    private final String text;
    private final List<Answer> answerList;
    private final String correctAnswerId;
    private final int score;

    /**
     * Default constructor
     * @param id question id
     * @param text question text
     * @param answerList list of the answer objects
     * @param correctAnswerId id of the correct answer
     * @param score score for the correct answer
     */
    public Question(
        final String id,
        final String text,
        final List<Answer> answerList,
        final String correctAnswerId,
        final int score
    ) {
        this.id = id;
        this.text = text;
        this.answerList = answerList;
        this.correctAnswerId = correctAnswerId;
        this.score = score;
    }

    public String getQuestionId() {
        return id;
    }

    public String getQuestionText() {
        return text;
    }

    public List<Answer> getAnswers() {
        return answerList;
    }

    public String getCorrectAnswerId() {
        return correctAnswerId;
    }

    public int getScore() {
        return score;
    }
}
