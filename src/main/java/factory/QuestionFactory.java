
package factory;

import models.*;


public class QuestionFactory {
    

    
    public static Question createQuestion(String type, int id, int quizId, String text, 
                                         int points, String options, String correctAnswer) {
        switch (type.toLowerCase()) {
            case "multiplechoice":
                return new MultipleChoiceQuestion(id, quizId, text, points, options, correctAnswer);
            case "truefalse":
                return new TrueFalseQuestion(id, quizId, text, points, options, correctAnswer);
            case "shortanswer":
                return new ShortAnswerQuestion(id, quizId, text, points, options, correctAnswer);
            default:
                throw new IllegalArgumentException("Unknown question type: " + type);
        }
    }
    
    public static String[] getAvailableQuestionTypes() {
        return new String[]{"MultipleChoice", "TrueFalse", "ShortAnswer"};
    }
}
   
