package ITQuiz.log;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/logs")
public class LogController {
    private final LogService logService;
    
    public LogController(LogService logService) {
        this.logService = logService;
    }
    
    @GetMapping("/count")
    public ResponseEntity<List<UserQuestionCount>> getCount() {
        List<UserQuestionCount> logs = logService.getCount();
        return ResponseEntity.ok(logs);
    }
    
}
