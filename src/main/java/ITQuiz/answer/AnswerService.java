package ITQuiz.answer;

import org.springframework.stereotype.Service;

import ITQuiz.exception.AnswerNotFoundException;

@Service
public class AnswerService {
    private final AnswerRepository answerRepository;

    public AnswerService(AnswerRepository answerRepository) {
        this.answerRepository = answerRepository;
    }

    public Answer getAnswerById(Integer id) {
        return answerRepository.findById(id)
            .orElseThrow(() -> new AnswerNotFoundException("Answer with id " + id + " not found"));
    }

    // This method should only be used for true/false questions
    public Boolean getBooleanAnswer(Integer questionId) {
        return answerRepository.findByQuestionId(questionId).getIsCorrect();
    }

    public void saveAnswer(Answer answer) {
        answerRepository.save(answer);
    }
    
    public void deleteAnswer(Integer id) {
        answerRepository.deleteById(id);
    }
}
