
package models;

import org.json.JSONArray;
import org.json.JSONObject;

public class MultipleChoiceQuestion extends Question {
    
    public MultipleChoiceQuestion(int id, int quizId, String questionText, 
                                 int points, String options, String correctAnswer) {
        super(id, quizId, questionText, "multiplechoice", points, options, correctAnswer);
    }
    
    @Override
    public boolean checkAnswer(String userAnswer) {
        return userAnswer != null && userAnswer.equalsIgnoreCase(correctAnswer);
    }
    
    public JSONArray getOptionsArray() {
        try {
            return new JSONArray(options);
        } catch (Exception e) {
            return new JSONArray();
        }
    }
}
    
