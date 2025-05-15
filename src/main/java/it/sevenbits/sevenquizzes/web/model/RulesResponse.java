package it.sevenbits.sevenquizzes.web.model;

/**
 * Model for rules response
 */
public class RulesResponse {
    private final String rules;

    /**
     * Default constructor
     * @param rules rules text
     */
    public RulesResponse(final String rules) {
        this.rules = rules;
    }

    public String getRules() {
        return rules;
    }
}
