
package models;


public class TrueFalseQuestion extends Question {
    
    public TrueFalseQuestion(int id, int quizId, String questionText, 
                            int points, String options, String correctAnswer) {
        super(id, quizId, questionText, "truefalse", points, options, correctAnswer);
    }
    
    @Override
    public boolean checkAnswer(String userAnswer) {
        return userAnswer != null && 
               userAnswer.equalsIgnoreCase(correctAnswer);
    }
}
    

