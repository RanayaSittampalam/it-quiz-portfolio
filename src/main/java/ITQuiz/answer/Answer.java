package ITQuiz.answer;

import ITQuiz.question.Question;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "answers")
public class Answer {
    @Id
    @Column(name = "ID")
    private Integer ID;
    @Column(name = "answer")
    private String answer;
    @Column(name = "is_correct")
    private Boolean isCorrect;
    @ManyToOne
    @JoinColumn (name = "question_ID", insertable = false, updatable = false)
    @JsonBackReference
    private Question question;

    public Answer() {}

    public Answer(Integer ID, String answer, Boolean isCorrect) {
        this.ID = ID;
        this.answer = answer;
        this.isCorrect = isCorrect;
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public Boolean getIsCorrect () {
        return isCorrect;
    }

    public void setIsCorrect(Boolean isCorrect) {
        this.isCorrect = isCorrect;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }
}
