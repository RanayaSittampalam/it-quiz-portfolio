package ITQuiz.question;

import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<ITQuiz.question.Question, Integer> {
}
