
package models;

    
   

public abstract class Question implements Cloneable {
    protected int id;
    protected int quizId;
    protected String questionText;
    protected String questionType;
    protected int points;
    protected String options;
    protected String correctAnswer;
    
    public Question() {}
    
    public Question(int id, int quizId, String questionText, String questionType, 
                   int points, String options, String correctAnswer) {
        this.id = id;
        this.quizId = quizId;
        this.questionText = questionText;
        this.questionType = questionType;
        this.points = points;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
    
    public abstract boolean checkAnswer(String userAnswer);
    
    @Override
    public Question clone() {
        try {
            return (Question) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning not supported", e);
        }
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getQuizId() { return quizId; }
    public void setQuizId(int quizId) { this.quizId = quizId; }
    
    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    
    public String getQuestionType() { return questionType; }
    public void setQuestionType(String questionType) { this.questionType = questionType; }
    
    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }
    
    public String getOptions() { return options; }
    public void setOptions(String options) { this.options = options; }
    
    public String getCorrectAnswer() { return correctAnswer; }
    public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer; }
}
