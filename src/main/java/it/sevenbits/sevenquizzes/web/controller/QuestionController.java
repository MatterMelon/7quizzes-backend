package it.sevenbits.sevenquizzes.web.controller;

import it.sevenbits.sevenquizzes.core.model.AnswerInfo;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import it.sevenbits.sevenquizzes.core.service.room.IRoomService;
import it.sevenbits.sevenquizzes.exception.QuestionNotFoundException;
import it.sevenbits.sevenquizzes.exception.UserExistsInAnotherRoomException;
import it.sevenbits.sevenquizzes.web.model.AnswerIdBody;
import it.sevenbits.sevenquizzes.web.model.AnswerResponse;
import it.sevenbits.sevenquizzes.web.model.QuestionDetails;
import it.sevenbits.sevenquizzes.web.model.WrongAnswerResponse;
import it.sevenbits.sevenquizzes.web.security.AuthRoleRequired;
import it.sevenbits.sevenquizzes.web.security.IUserCredentials;
import org.springframework.dao.EmptyResultDataAccessException;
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
    private final IRoomService roomService;

    /**
     * Default constructor
     * @param questionService question service bean
     * @param roomService room service bean
     */
    public QuestionController(
            final IQuestionService questionService,
            final IRoomService roomService
    ) {
        this.questionService = questionService;
        this.roomService = roomService;
    }

    /**
     * Returns question details by its id
     * @param roomId room id
     * @param questionId question id
     * @return question
     * @throws Exception e
     */
    @GetMapping(path = "rooms/{roomId}/game/question/{questionId}")
    @AuthRoleRequired("USER")
    public ResponseEntity<QuestionDetails> getQuestionDetailsById(
            @PathVariable final String roomId,
            @PathVariable final String questionId
    ) throws Exception {
        try {
            roomService.getRoomById(roomId);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        try {
            Question question = questionService.getGameQuestionById(roomId, questionId);
            QuestionDetails response = new QuestionDetails(
                    question.getQuestionId(),
                    question.getQuestionText(),
                    question.getAnswers()
            );
            return ResponseEntity.ok(response);
        } catch (QuestionNotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Answer the question
     * @param roomId room id
     * @param questionId question id
     * @param answerId answer id
     * @param userCredentials user credentials
     * @return answer response
     */
    @PostMapping(value = "/rooms/{roomId}/game/question/{questionId}/answer")
    @AuthRoleRequired("USER")
    public ResponseEntity<Object> answer(
            @PathVariable final String roomId,
            @PathVariable final String questionId,
            @RequestBody final AnswerIdBody answerId,
            final IUserCredentials userCredentials
    ) {
        try {
            AnswerInfo answerInfo = questionService.answer(
                    roomId, userCredentials.getId(), questionId, answerId.getAnswerId()
            );

            if (!answerInfo.getIsQuestionCorrect()) {
                WrongAnswerResponse response = new WrongAnswerResponse(answerInfo.getNextQuestionId(), answerInfo.getPlayerScore());
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            }

            Question question = answerInfo.getQuestion();

            AnswerResponse response = new AnswerResponse(
                    question.getCorrectAnswerId(),
                    answerInfo.getNextQuestionId(),
                    answerInfo.getPlayerScore(),
                    question.getScore()
            );
            return ResponseEntity.ok(response);
        } catch (UserExistsInAnotherRoomException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
