package it.sevenbits.sevenquizzes.core.model;

/**
 * Answer model.
 */
public class Answer {
    private final String id;
    private final String text;

    /**
     * Default constructor
     * @param id answer id
     * @param text answer text
     */
    public Answer(
        final String id,
        final String text
    ) {
        this.id = id;
        this.text = text;
    }

    public String getAnswerId() {
        return id;
    }

    public String getAnswerText() {
        return text;
    }
}
