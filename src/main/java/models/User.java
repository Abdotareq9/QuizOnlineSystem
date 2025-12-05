
package models;


public class User {
    private int id;
    private String username;
    private String password;
    private String email;
    private String role; // "ADMIN" أو "STUDENT" فقط
    
    // Constructors
    public User() {}
    
    public User(int id, String username, String email, String role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
        this.password = "default123";
    }
    
    public User(int id, String username, String email, String role, String password) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
        this.password = password;
    }
    
    // Getters
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setEmail(String email) { this.email = email; }
    public void setRole(String role) { this.role = role; }
    
    // Check password
    public boolean checkPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
    
    // التحقق من الرول (بدون Teacher)
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }
    
    public boolean isStudent() {
        return "STUDENT".equalsIgnoreCase(role);
    }
    
    // التحقق من صلاحيات إنشاء الكويزات
    public boolean canCreateQuiz() {
        return isAdmin(); // فقط ADMIN يمكنه إنشاء كويزات
    }
    
    @Override
    public String toString() {
        return username + " (" + role + ")";
    }
}
    
