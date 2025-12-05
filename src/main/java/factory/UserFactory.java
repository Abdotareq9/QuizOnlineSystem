
package factory;

import models.User;
import java.util.HashMap;
import java.util.Map;


public class UserFactory {
    // قاعدة بيانات المستخدمين (بدون Teacher)
    private static Map<String, User> usersDatabase = new HashMap<>();
    
    static {
        // إضافة مستخدمين افتراضيين (بدون Teacher)
        usersDatabase.put("admin", new User(1, "admin", "admin@quiz.com", "ADMIN", "admin123"));
        usersDatabase.put("student", new User(2, "student", "student@quiz.com", "STUDENT", "student123"));
        usersDatabase.put("ahmed", new User(3, "ahmed", "ahmed@quiz.com", "STUDENT", "123456"));
        usersDatabase.put("sara", new User(4, "sara", "sara@quiz.com", "STUDENT", "654321"));
        usersDatabase.put("ali", new User(5, "ali", "ali@quiz.com", "STUDENT", "112233"));
    }
    
    public static User createUser(String role, String username, String email, String password) {
        return new User(0, username, email, role, password);
    }
    
    public static User createUser(String role, int id, String username, String email) {
        return new User(id, username, email, role);
    }
    
    // مصادقة المستخدم
    public static User authenticate(String username, String password) {
        User user = usersDatabase.get(username.toLowerCase());
        if (user != null && user.checkPassword(password)) {
            return user;
        }
        return null;
    }
    
    // تسجيل مستخدم جديد (فقط ADMIN أو STUDENT)
    public static User register(String username, String password, String email, String role) {
        // التحقق من الرول المسموح به
        if (!role.equals("ADMIN") && !role.equals("STUDENT")) {
            return null; // رول غير مسموح به
        }
        
        if (usersDatabase.containsKey(username.toLowerCase())) {
            return null; // المستخدم موجود بالفعل
        }
        
        int newId = usersDatabase.size() + 1;
        User newUser = new User(newId, username, email, role, password);
        usersDatabase.put(username.toLowerCase(), newUser);
        return newUser;
    }
    
    // الرولات المتاحة الآن (بدون TEACHER)
    public static String[] getAvailableRoles() {
        return new String[]{"ADMIN", "STUDENT"};
    }
    
    // جلب جميع المستخدمين
    public static Map<String, User> getAllUsers() {
        return new HashMap<>(usersDatabase);
    }
    
    // التحقق من الصلاحيات
    public static boolean canCreateQuiz(String role) {
        return role.equals("ADMIN"); // فقط ADMIN يمكنه إنشاء كويزات
    }
}
