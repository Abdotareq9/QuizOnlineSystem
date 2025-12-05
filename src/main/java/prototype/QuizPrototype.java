
package prototype;

import models.Quiz;
import models.Question;
import java.util.ArrayList;
import java.util.List;



public class QuizPrototype implements Cloneable {
    private Quiz quiz;
    private List<Question> questions;
    
    public QuizPrototype(Quiz quiz, List<Question> questions) {
        this.quiz = quiz;
        this.questions = new ArrayList<>(questions);
    }
    
    public QuizPrototype(Quiz quiz) {
        this.quiz = quiz;
        this.questions = new ArrayList<>();
    }
    
    @Override
    public QuizPrototype clone() {
        try {
            QuizPrototype cloned = (QuizPrototype) super.clone();
            cloned.quiz = new Quiz(
                quiz.getId(),
                quiz.getTitle(),
                quiz.getDescription(),
                quiz.getCreatedBy(),
                
                quiz.getDurationMinutes()
            );
            cloned.questions = new ArrayList<>();
            for (Question q : questions) {
                cloned.questions.add(q.clone());
            }
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning not supported", e);
        }
    }
    
    public void setQuizTitle(String newTitle) {
        this.quiz = new Quiz(
            quiz.getId(),
            newTitle,
            quiz.getDescription(),
            quiz.getCreatedBy(),
            
            quiz.getDurationMinutes()
        );
    }
    
    public Quiz getQuiz() {
        return quiz;
    }
    
    public List<Question> getQuestions() {
        return new ArrayList<>(questions);
    }
}
    
