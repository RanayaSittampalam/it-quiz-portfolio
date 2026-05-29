package ITQuiz.answer;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/answers")
@RestController
public class AnswerController {
    private final AnswerService answerService;

    AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }

    @GetMapping("/getById/{id}")
    ResponseEntity<Answer> getById(@PathVariable Integer id) {
        Answer answer = answerService.getAnswerById(id);
        return ResponseEntity.ok(answer);
    }
}
