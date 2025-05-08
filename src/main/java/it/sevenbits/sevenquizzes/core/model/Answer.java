package it.sevenbits.sevenquizzes.core.model;

/**
 * Answer model.
 */
public class Answer {
    private final String id;
    private final String text;
    private final String questionId;

    /**
     * Default constructor
     * @param id answer id
     * @param text answer text
     * @param questionId id of the question
     */
    public Answer(
        final String id,
        final String text,
        final String questionId
    ) {
        this.id = id;
        this.text = text;
        this.questionId = questionId;
    }

    public String getAnswerId() {
        return id;
    }

    public String getAnswerText() {
        return text;
    }
}
