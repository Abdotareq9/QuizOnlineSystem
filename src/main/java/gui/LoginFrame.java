
package gui;



import models.User;
import factory.UserFactory;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    
    public LoginFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Online Quiz System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        
        // اللوحة الرئيسية
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // العنوان
        JLabel titleLabel = new JLabel("🎓 Online Quiz System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(25, 25, 112));
        
        // لوحة تسجيل الدخول
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        loginPanel.add(new JLabel("Username:"), gbc);
        
        gbc.gridx = 1;
        usernameField = new JTextField(20);
        usernameField.setText("admin");
        loginPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 1;
        loginPanel.add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        passwordField.setText("admin123");
        loginPanel.add(passwordField, gbc);
        
        // مسافة
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        loginPanel.add(Box.createVerticalStrut(20), gbc);
        
        // أزرار Login و Exit فقط
        gbc.gridy = 3;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        JButton loginBtn = createButton("Login", new Color(70, 130, 180));
        JButton exitBtn = createButton("Exit", new Color(220, 20, 60));
        
        buttonPanel.add(loginBtn);
        buttonPanel.add(exitBtn);
        loginPanel.add(buttonPanel, gbc);
        
        // معلومات مساعدة صغيرة
        gbc.gridy = 4;
        JLabel helpLabel = new JLabel(
            "<html><center><small>💡 Try: admin / admin123</small></center></html>",
            SwingConstants.CENTER
        );
        helpLabel.setForeground(Color.GRAY);
        loginPanel.add(helpLabel, gbc);
        
        // إضافة المكونات
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(loginPanel, BorderLayout.CENTER);
        
        // إضافة Action Listeners
        loginBtn.addActionListener(e -> login());
        exitBtn.addActionListener(e -> System.exit(0));
        
        // Enter key للدخول
        passwordField.addActionListener(e -> login());
        
        setContentPane(mainPanel);
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter username and password",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        User currentUser = UserFactory.authenticate(username, password);
        
        if (currentUser != null) {
            String roleIcon = currentUser.isAdmin() ? "👑" : "👨‍🎓";
            
            JOptionPane.showMessageDialog(this,
                "✅ Login Successful!\n\n" +
                roleIcon + " Welcome, " + currentUser.getUsername() + "!",
                "Welcome", JOptionPane.INFORMATION_MESSAGE);
            
            openMainFrame(currentUser);
        } else {
            JOptionPane.showMessageDialog(this,
                "❌ Invalid username or password\n\n" +
                "Try:\n" +
                "• Username: admin\n" +
                "• Password: admin123",
                "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openMainFrame(User user) {
        dispose(); // إغلاق نافذة تسجيل الدخول
        
        SwingUtilities.invokeLater(() -> {
            // استدعاء MainFrame مباشرة
            MainFrame mainFrame = new MainFrame(user);
            mainFrame.setVisible(true);
        });
    }
}