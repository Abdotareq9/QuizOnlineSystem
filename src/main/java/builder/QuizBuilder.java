
package builder;

import models.Quiz;
import models.Question;
import java.util.ArrayList;
import java.util.List;


public class QuizBuilder {
    
   
    private String title;
    private String description;
    private int createdBy;
    private int durationMinutes = 30;
    private List<Question> questions = new ArrayList<>();
    
    public QuizBuilder setTitle(String title) {
        this.title = title;
        return this;
    }
    
    public QuizBuilder setDescription(String description) {
        this.description = description;
        return this;
    }
    
    public QuizBuilder setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    
    public QuizBuilder setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
        return this;
    }
    
    public QuizBuilder addQuestion(Question question) {
        this.questions.add(question);
        return this;
    }
    
    public Quiz build() {
        if (title == null || title.isEmpty()) {
            throw new IllegalStateException("Title is required");
        }
        if (createdBy <= 0) {
            throw new IllegalStateException("Created by user ID is required");
        }
        
        Quiz quiz = new Quiz(0, title, description, createdBy, null, durationMinutes);
        quiz.setQuestions(new ArrayList<>(questions));
        return quiz;
    }
    
    public static Quiz createSampleQuiz(int userId) {
        QuizBuilder builder = new QuizBuilder()
            .setTitle("Java Programming Quiz")
            .setDescription("Test your Java knowledge")
            .setCreatedBy(userId)
            .setDurationMinutes(45);
        
        return builder.build();
    }
}
    
