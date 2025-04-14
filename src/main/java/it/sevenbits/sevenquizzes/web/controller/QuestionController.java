package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.model.AnswerInfo;
import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import it.sevenbits.sevenquizzes.web.model.AnswerIdBody;
import it.sevenbits.sevenquizzes.web.model.AnswerResponse;
import it.sevenbits.sevenquizzes.web.model.QuestionDetails;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Handles question related requests
 */
@RestController
public class QuestionController {
    private final IQuestionService questionService;
    private final IGameRepository gameRepository;

    /**
     * Default constructor
     * @param questionService question service bean
     * @param gameRepository game repository bean
     */
    public QuestionController(final IQuestionService questionService, final IGameRepository gameRepository) {
        this.questionService = questionService;
        this.gameRepository = gameRepository;
    }

    /**
     * Returns question details by its id
     * @param roomId room id
     * @param questionId question id
     * @return question
     * @throws Exception e
     */
    @GetMapping(path = "rooms/{roomId}/game/question/{questionId}")
    public ResponseEntity<QuestionDetails> getQuestionDetailsById(
            @PathVariable final String roomId,
            @PathVariable final String questionId
    ) throws Exception {
        Question question = questionService.getQuestionById(questionId);
        if (question == null) {
            return ResponseEntity.notFound().build();
        }
        QuestionDetails response = new QuestionDetails(
                question.getQuestionId(),
                question.getQuestionText(),
                question.getAnswers()
        );

        return ResponseEntity.ok(response);
    }

    /**
     * Answer the question
     * @param roomId room id
     * @param questionId question id
     * @param answerId answer id
     * @return answer response
     */
    @PostMapping(value = "/rooms/{roomId}/game/question/{questionId}/answer")
    public ResponseEntity<AnswerResponse> answer(
            @PathVariable final String roomId,
            @PathVariable final String questionId,
            @RequestBody final AnswerIdBody answerId
    ) {
        try {
            AnswerInfo answerInfo = questionService.answer(roomId, questionId, answerId.getAnswerId());
            Game game = answerInfo.getGame();
            Question question = answerInfo.getQuestion();

            AnswerResponse response = new AnswerResponse(
                    question.getCorrectAnswerId(),
                    answerInfo.getNextQuestionId(),
                    game.getTotalScore(),
                    question.getScore()
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
