package ITQuiz.question;

import java.util.List;

import org.springframework.stereotype.Service;

import ITQuiz.answer.AnswerService;
import ITQuiz.auth.AuthContext;
import ITQuiz.exception.QuestionBadTypeException;
import ITQuiz.exception.QuestionNotFoundException;
import ITQuiz.log.Log;
import ITQuiz.log.LogService;

@Service
public class QuestionService {
    private final QuestionRepository questionRepository;
    private final AnswerService answerService;
    private final LogService logService;
    private final AuthContext authContext;

    public QuestionService(QuestionRepository questionRepository, AnswerService answerService, LogService logService, AuthContext authContext) {
        this.logService = logService;
        this.questionRepository = questionRepository;
        this.answerService = answerService;
        this.authContext = authContext;
    }

    public List<Question> getFilteredQuestions(String category, String difficulty, String questionType) {
        List<Question> questions = getAllQuestions();
        
        if (category != null && !category.isEmpty()) { questions = getQuestionsByCategory(questions, category); }
        if (difficulty != null && !difficulty.isEmpty()) { questions = getQuestionsByDifficulty(questions, difficulty);}
        if (questionType != null && !questionType.isEmpty()) { questions = getQuestionsByQuestionType(questions, questionType); }

        return questions;
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public List<Question> getQuestionsByCategory(List<Question> questions, String category) {
        List<Question> filteredList = questions.stream()
            .filter(question -> question.getCategory().equalsIgnoreCase(category))
            .toList();
        return filteredList;
    }
    
    public List<Question> getQuestionsByDifficulty(List<Question> questions, String difficulty) {
        List<Question> filteredList = questions.stream()
            .filter(question -> question.getDifficulty().equalsIgnoreCase(difficulty))
            .toList();
        return filteredList;
    }

    public List<Question> getQuestionsByQuestionType(List<Question> questions, String questionType) {
        List<Question> filteredList = questions.stream()
            .filter(question -> question.getQuestionType().equalsIgnoreCase(questionType))
            .toList();
        return filteredList;
    }

    public Question getQuestionById(Integer id) {
        return questionRepository.findById(id)
            .orElseThrow(() -> new QuestionNotFoundException("Question with id " + id + " not found"));
    }

    public String check(Integer booleanInteger, Integer id) {
        Boolean booleanValue = booleanInteger == 1;
        Question question = questionRepository.findById(id)
            .orElseThrow(() -> new QuestionNotFoundException("Question with id " + id + " not found"));
        if (!question.getQuestionType().equalsIgnoreCase("true/false")) {
            throw new QuestionBadTypeException("Question with id " + id + " is not a true/false question");
        }
        Boolean isCorrect = answerService.getBooleanAnswer(id);
        if (booleanValue == isCorrect) {
            logService.saveLog(new Log(question.getID(), authContext.getUserId(), authContext.getUsername())); 
            return "correct";
        }
        return "incorrect";
    }

    public Question addQuestion(Question question) {
        return questionRepository.save(question);
    }

    public Question updateQuestion(Integer id, Question question) {
        Question existingQuestion = questionRepository.findById(id)
            .orElseThrow(() -> new QuestionNotFoundException("Question with id " + id + " not found"));
        existingQuestion.setCategory(question.getCategory());
        existingQuestion.setDifficulty(question.getDifficulty());
        existingQuestion.setQuestionType(question.getQuestionType());
        existingQuestion.setQuestionText(question.getQuestionText());
        return questionRepository.save(existingQuestion);
    }

    public void deleteQuestion(Integer id) {
        questionRepository.deleteById(id);
    }
}
