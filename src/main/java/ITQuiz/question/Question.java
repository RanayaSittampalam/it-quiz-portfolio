package ITQuiz.question;

import ITQuiz.answer.Answer;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "questions")
public class Question {
    @Id
    @Column(name = "ID")
    private Integer ID;
    @Column(name = "question")
    private String question;
    @Column(name = "category")
    private String category;
    @Column(name = "difficulty")
    private String difficulty;
    @Column (name = "question_type")
    private String questionType;
    @OneToMany(mappedBy = "question", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Answer> answers = new ArrayList<>();

    public Question() {}

    public Question(Integer ID, String question, String category, String difficulty, String questionType) {
        this.ID = ID;
        this.question = question;
        this.category = category;
        this.difficulty = difficulty;
        this.questionType = questionType;
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public String getQuestionText() {
        return question;
    }

    public void setQuestionText(String question) {
        this.question = question;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getQuestionType() {
        return questionType;
    }

    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }
}
