package ITQuiz.log;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends JpaRepository<Log, Integer> {
    @Query("""
        SELECT new ITQuiz.log.UserQuestionCount(
        COUNT(question_id), user_id, username)
        FROM Log 
        GROUP BY user_id
        """)
    List<UserQuestionCount> countDistinctQuestionsPerUser();  
}
