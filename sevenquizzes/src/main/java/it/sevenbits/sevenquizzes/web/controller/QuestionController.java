package it.sevenbits.sevenquizzes.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import it.sevenbits.sevenquizzes.core.model.Answer;
import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.Question;
import it.sevenbits.sevenquizzes.core.repository.game.IGameRepository;
import it.sevenbits.sevenquizzes.core.service.question.IQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Handles question related requests
 */
@Controller
public class QuestionController {
    private final IQuestionService questionService;
    private final IGameRepository gameRepository;
    @Autowired
    private ObjectMapper mapper;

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
     */
    @GetMapping(path = "rooms/{roomId}/game/question/{questionId}")
    @ResponseBody
    public ResponseEntity<ObjectNode> getQuestionDetailsById(@PathVariable final String roomId, @PathVariable final String questionId) {
        Question question = questionService.getQuestionById(questionId);
        if (question == null) {
            return ResponseEntity.notFound().build();
        }

        ArrayNode answerList = mapper.createArrayNode();
        for (Answer answer : question.getAnswers()) {
            ObjectNode answerNode = mapper.createObjectNode();
            answerNode.put("answerId", answer.getAnswerId());
            answerNode.put("answerText", answer.getAnswerText());
            answerList.add(answerNode);
        }

        ObjectNode questionDetails = mapper.createObjectNode();
        questionDetails.put("questionId", question.getQuestionId());
        questionDetails.put("questionText", question.getQuestionText());
        questionDetails.set("answersList", answerList);

        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(questionDetails);
    }

    /**
     * Answer the question
     * @param roomId room id
     * @param questionId question id
     * @param answerId answer id
     * @return answer response
     */
    @RequestMapping(value = "/rooms/{roomId}/game/question/{questionId}/answer", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<ObjectNode> answer(
            @PathVariable final String roomId,
            @PathVariable final String questionId,
            @RequestBody final String answerId
    ) {
        try {
            questionService.answer(questionId, answerId);

            Question question = questionService.getQuestionById(questionId);

            // Берем пока что единственную замоканную игру
            Game game = gameRepository.getGames().get(0);

            ObjectNode response = mapper.createObjectNode();
            response.put("correctAnswerId", question.getCorrectAnswerId());
            response.put("nextQuestionId", questionService.getNextQuestionId(questionId));
            response.put("totalScore", game.getTotalScore());
            response.put("questionScore", question.getScore());

            return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(response);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
