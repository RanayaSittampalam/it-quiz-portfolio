package ITQuiz.log;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class LogService {
    private final LogRepository logRepository;

    public LogService(LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    public List<UserQuestionCount> getCount() {
        return logRepository.countDistinctQuestionsPerUser();
    }

    public void saveLog(Log log) {
        if(!logRepository.findById(log.getQuestion_id()).isPresent()) {
            logRepository.save(log);
        }
    }
}
