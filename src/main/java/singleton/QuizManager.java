
package singleton;




import database.DatabaseConnection;
import models.Quiz;
import models.Question;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizManager {
    private static QuizManager instance;
    private Connection connection;
    
    private QuizManager() {
        connection = DatabaseConnection.getInstance().getConnection();
    }
    
    public static synchronized QuizManager getInstance() {
        if (instance == null) {
            instance = new QuizManager();
        }
        return instance;
    }
    
    public int createQuiz(String title, String description, int createdBy, int duration) {
        String sql = "INSERT INTO quizzes(title, description, created_by, duration_minutes) VALUES(?,?,?,?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, title);
            pstmt.setString(2, description);
            pstmt.setInt(3, createdBy);
            pstmt.setInt(4, duration);
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int quizId = rs.getInt(1);
                return quizId;
            }
        } catch (SQLException e) {
            System.out.println("❌ Error creating quiz: " + e.getMessage());
        }
        return -1;
    }
    
    // دالة جديدة لحفظ الأسئلة
    public boolean saveQuestions(int quizId, List<Question> questions) {
        String sql = "INSERT INTO questions(quiz_id, question_text, question_type, points, options, correct_answer) VALUES(?,?,?,?,?,?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            for (Question question : questions) {
                pstmt.setInt(1, quizId);
                pstmt.setString(2, question.getQuestionText());
                pstmt.setString(3, question.getQuestionType());
                pstmt.setInt(4, question.getPoints());
                pstmt.setString(5, question.getOptions());
                pstmt.setString(6, question.getCorrectAnswer());
                pstmt.addBatch();
            }
            
            pstmt.executeBatch();
            System.out.println("✅ Saved " + questions.size() + " questions for quiz ID: " + quizId);
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Error saving questions: " + e.getMessage());
            return false;
        }
    }
    
    public List<Quiz> getAllQuizzes() {
        List<Quiz> quizzes = new ArrayList<>();
        String sql = "SELECT * FROM quizzes ORDER BY created_at DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                quizzes.add(new Quiz(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getInt("created_by"),
                    rs.getInt("duration_minutes")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error loading quizzes: " + e.getMessage());
        }
        return quizzes;
    }
    
    public Quiz getQuizById(int quizId) {
        String sql = "SELECT * FROM quizzes WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, quizId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Quiz quiz = new Quiz(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getInt("created_by"),
                    rs.getInt("duration_minutes")
                );
                
                // Load questions for this quiz
                List<Question> questions = getQuestionsForQuiz(quizId);
                quiz.setQuestions(questions);
                
                return quiz;
            }
        } catch (SQLException e) {
            System.out.println("❌ Error loading quiz: " + e.getMessage());
        }
        return null;
    }
    
    public List<Question> getQuestionsForQuiz(int quizId) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE quiz_id = ? ORDER BY id";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, quizId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Question question = new Question(
                    rs.getInt("id"),
                    rs.getInt("quiz_id"),
                    rs.getString("question_text"),
                    rs.getString("question_type"),
                    rs.getInt("points"),
                    rs.getString("options"),
                    rs.getString("correct_answer")
                ) {
                    @Override
                    public boolean checkAnswer(String userAnswer) {
                        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                    }
                };
                questions.add(question);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error loading questions: " + e.getMessage());
        }
        return questions;
    }
}

