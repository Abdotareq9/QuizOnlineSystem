
package models;

import java.util.ArrayList;
import java.util.List;

public class Quiz {
    private int id;
    private String title;
    private String description;
    private int createdBy; // ID اليوزر اللي أنشأ الكويز
    private int durationMinutes;
    private List<Question> questions;
    
    public Quiz() {
        this.questions = new ArrayList<>();
    }
    
    public Quiz(int id, String title, String description, int createdBy, int durationMinutes) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.createdBy = createdBy;
        this.durationMinutes = durationMinutes;
        this.questions = new ArrayList<>();
    }

    public Quiz(int i, String title, String description, int createdBy, Object object, int durationMinutes) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getCreatedBy() { return createdBy; }
    public int getDurationMinutes() { return durationMinutes; }
    public List<Question> getQuestions() { return questions; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
    
    // Methods
    public void addQuestion(Question question) {
        this.questions.add(question);
    }
    
    public int getTotalPoints() {
        return questions.stream().mapToInt(Question::getPoints).sum();
    }
    
    public int getQuestionCount() {
        return questions.size();
    }
    
    @Override
    public String toString() {
        return title + " (" + durationMinutes + " min, " + questions.size() + " questions)";
    }
}