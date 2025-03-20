package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * AnswerId query model
 */
public class AnswerIdBody {
    private final String answerId;

    /**
     * Default constructor
     * @param answerId id
     */
    @JsonCreator
    public AnswerIdBody(@JsonProperty("answerId") final String answerId) {
        this.answerId = answerId;
    }

    public String getAnswerId() {
        return answerId;
    }
}
