
package models;

public class ShortAnswerQuestion extends Question {
    
    public ShortAnswerQuestion(int id, int quizId, String questionText, 
                              int points, String options, String correctAnswer) {
        super(id, quizId, questionText, "shortanswer", points, options, correctAnswer);
    }
    
    @Override
    public boolean checkAnswer(String userAnswer) {
        if (userAnswer == null || correctAnswer == null) return false;
        return userAnswer.trim().equalsIgnoreCase(correctAnswer.trim());
    }
}
    