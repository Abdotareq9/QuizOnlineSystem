
package database;




import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.File;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;
    private String url = "jdbc:sqlite:data/quiz_database.db";
    
    private DatabaseConnection() {
        try {
            // إنشاء مجلد data إذا لم يكن موجوداً
            File dataDir = new File("data");
            if (!dataDir.exists()) {
                boolean created = dataDir.mkdir();
                if (created) {
                    System.out.println("✅ Created data directory");
                }
            }
            
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(url);
            initializeDatabase();
            System.out.println("✅ Database connected successfully!");
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("❌ Database error: " + e.getMessage());
            // لا تطبع stack trace كامل، فقط الرسالة
        }
    }
    
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    public Connection getConnection() {
        return connection;
    }
    
    private void initializeDatabase() {
        String[] createTables = {
            "CREATE TABLE IF NOT EXISTS users (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "username VARCHAR(50) UNIQUE NOT NULL," +
            "password VARCHAR(100) NOT NULL," +
            "email VARCHAR(100)," +
            "role VARCHAR(20) NOT NULL," +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
            
            "CREATE TABLE IF NOT EXISTS quizzes (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "title VARCHAR(200) NOT NULL," +
            "description TEXT," +
            "created_by INTEGER," +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
            "duration_minutes INTEGER DEFAULT 30," +
            "FOREIGN KEY (created_by) REFERENCES users(id))",
            
            "CREATE TABLE IF NOT EXISTS questions (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "quiz_id INTEGER NOT NULL," +
            "question_text TEXT NOT NULL," +
            "question_type VARCHAR(50) NOT NULL," +
            "points INTEGER DEFAULT 1," +
            "options TEXT," +
            "correct_answer TEXT," +
            "FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE)",
            
            "CREATE TABLE IF NOT EXISTS quiz_results (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "quiz_id INTEGER NOT NULL," +
            "user_id INTEGER NOT NULL," +
            "score INTEGER NOT NULL," +
            "total_questions INTEGER NOT NULL," +
            "percentage REAL NOT NULL," +
            "taken_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
            "time_taken_seconds INTEGER," +
            "FOREIGN KEY (quiz_id) REFERENCES quizzes(id)," +
            "FOREIGN KEY (user_id) REFERENCES users(id))"
        };
        
        try (Statement stmt = connection.createStatement()) {
            for (String sql : createTables) {
                stmt.execute(sql);
            }
            System.out.println("✅ Database tables created successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Error creating tables: " + e.getMessage());
        }
    }
}