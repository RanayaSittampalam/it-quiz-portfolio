package ITQuiz.question;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/questions")
@RestController
public class QuestionController {
    private final QuestionService questionService;

    QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/get")
    public ResponseEntity<List<Question>> getFilteredQuestions(
        @RequestParam( required = false) String category,
        @RequestParam( required = false) String difficulty,
        @RequestParam( required = false) String questionType) {
        List<Question> questions = questionService.getFilteredQuestions(category, difficulty, questionType);
        return ResponseEntity.ok(questions);
    }

    // Budibase-safe getById version
    @GetMapping("/getById")
    public ResponseEntity<Question> getById(@RequestParam Integer id) {
        Question question = questionService.getQuestionById(id);
        return ResponseEntity.ok(question);
    }

    // Budibase cannot handle boolean values in the URL, so we use Integer instead
    // 0 = false, 1 = true
    // Budibase can also not receive boolean, so we send Strings
    @GetMapping("/check")
    public ResponseEntity<String> checkBoolean(
            @RequestParam Integer booleanInteger,
            @RequestParam Integer id) {
        String result = questionService.check(booleanInteger, id);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/add")
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
        Question newQuestion = questionService.addQuestion(question);
        return ResponseEntity.ok(newQuestion);
    }

    @PutMapping("/update")
    public ResponseEntity<Question> updateQuestion(@RequestBody Question question, @RequestParam Integer id) {
        Question updatedQuestion = questionService.updateQuestion(id, question);
        return ResponseEntity.ok(updatedQuestion);
    }
    
    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteQuestion(@RequestParam Integer id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
}
