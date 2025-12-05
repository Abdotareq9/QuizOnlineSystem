
package gui;

import models.User;
import javax.swing.*;
import java.awt.*;


public class RoleBasedFrame extends JFrame {
    private User currentUser;
    
    public RoleBasedFrame(User user) {
        this.currentUser = user;
        initComponents();
    }
    
    private void initComponents() {
        // تخصيص حسب الرول (بدون TEACHER)
        String title;
        Color bgColor;
        Color primaryColor;
        String icon;
        
        if (currentUser.isAdmin()) {
            title = "Online Quiz System - Admin Panel 👑";
            bgColor = new Color(255, 245, 245); // أحمر فاتح
            primaryColor = new Color(220, 20, 60); // أحمر
            icon = "👑";
        } else {
            title = "Online Quiz System - Student Panel 👨‍🎓";
            bgColor = new Color(240, 248, 255); // أزرق فاتح
            primaryColor = new Color(70, 130, 180); // أزرق
            icon = "👨‍🎓";
        }
        
        setTitle(title);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setLocationRelativeTo(null);
        
        // إنشاء القوائم
        createMenuBar();
        
        // إنشاء المحتوى الرئيسي
        createMainContent(bgColor, primaryColor, icon);
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        logoutItem.addActionListener(e -> logout());
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(logoutItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // Quiz Menu
        JMenu quizMenu = new JMenu("Quiz");
        
        if (currentUser.isAdmin()) {
            // فقط ADMIN يمكنه إنشاء كويزات
            JMenuItem createQuizItem = new JMenuItem("Create Quiz");
            createQuizItem.addActionListener(e -> createQuiz());
            quizMenu.add(createQuizItem);
            quizMenu.addSeparator();
        }
        
        JMenuItem takeQuizItem = new JMenuItem("Take Quiz");
        takeQuizItem.addActionListener(e -> takeQuiz());
        quizMenu.add(takeQuizItem);
        
        JMenuItem myResultsItem = new JMenuItem("My Results");
        myResultsItem.addActionListener(e -> viewResults());
        quizMenu.add(myResultsItem);
        
        // Admin Menu (للمسؤول فقط)
        if (currentUser.isAdmin()) {
            JMenu adminMenu = new JMenu("Admin");
            JMenuItem manageUsersItem = new JMenuItem("Manage Users");
            JMenuItem systemStatsItem = new JMenuItem("System Statistics");
            
            manageUsersItem.addActionListener(e -> manageUsers());
            systemStatsItem.addActionListener(e -> systemStats());
            
            adminMenu.add(manageUsersItem);
            adminMenu.add(systemStatsItem);
            menuBar.add(adminMenu);
        }
        
        // User Info
        String roleIcon = currentUser.isAdmin() ? "👑" : "👨‍🎓";
        JLabel userLabel = new JLabel(roleIcon + " " + currentUser.getUsername());
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        
        menuBar.add(fileMenu);
        menuBar.add(quizMenu);
        menuBar.add(Box.createHorizontalGlue());
        menuBar.add(userLabel);
        
        setJMenuBar(menuBar);
    }
    
    private void createMainContent(Color bgColor, Color primaryColor, String icon) {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(bgColor);
        
        // رأس الصفحة
        String roleTitle = currentUser.isAdmin() ? "System Administrator" : "Student";
        String roleDescription = currentUser.isAdmin() ? 
            "Full system control • Create quizzes • Manage users" : 
            "Take quizzes • View results • Track progress";
        
        String welcomeMessage = 
            "<html><center>" +
            "<h1 style='color:" + toHex(primaryColor) + ";'>" + icon + " Welcome, " + currentUser.getUsername() + "!</h1>" +
            "<h2 style='color:#555555;'>" + roleTitle + "</h2>" +
            "<h3 style='color:#777777;'>" + roleDescription + "</h3>" +
            "</center></html>";
        
        JLabel welcomeLabel = new JLabel(welcomeMessage, SwingConstants.CENTER);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 40, 0));
        
        // لوحة الإحصائيات
        JPanel statsPanel = createStatsPanel(primaryColor);
        
        // لوحة المهام السريعة
        JPanel quickActionsPanel = createQuickActionsPanel(primaryColor);
        
        // جمع كل اللوحات
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 20, 20));
        centerPanel.setBackground(bgColor);
        centerPanel.add(statsPanel);
        centerPanel.add(quickActionsPanel);
        
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
    }
    
    private String toHex(Color color) {
        return String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
    }
    
    private JPanel createStatsPanel(Color color) {
        JPanel panel = new JPanel(new GridLayout(2, 3, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("📊 Your Statistics"));
        panel.setBackground(Color.WHITE);
        
        // إحصائيات مختلفة حسب الرول
        String[][] stats;
        
        if (currentUser.isAdmin()) {
            stats = new String[][]{
                {"Total Quizzes", "15"},
                {"Active Students", "8"},
                {"Avg. Score", "76%"},
                {"Quizzes Today", "3"},
                {"System Uptime", "99.8%"},
                {"Storage Used", "2.3 GB"}
            };
        } else {
            stats = new String[][]{
                {"Quizzes Taken", "5"},
                {"Average Score", "85%"},
                {"Best Score", "98%"},
                {"Time Spent", "3h 20m"},
                {"Completed", "8/10"},
                {"Class Rank", "#3"}
            };
        }
        
        for (String[] stat : stats) {
            JPanel statPanel = new JPanel(new BorderLayout());
            statPanel.setBackground(new Color(245, 245, 245));
            statPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            JLabel nameLabel = new JLabel(stat[0], SwingConstants.CENTER);
            nameLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            nameLabel.setForeground(Color.DARK_GRAY);
            
            JLabel valueLabel = new JLabel(stat[1], SwingConstants.CENTER);
            valueLabel.setFont(new Font("Arial", Font.BOLD, 16));
            valueLabel.setForeground(color);
            
            statPanel.add(nameLabel, BorderLayout.NORTH);
            statPanel.add(valueLabel, BorderLayout.CENTER);
            panel.add(statPanel);
        }
        
        return panel;
    }
    
    private JPanel createQuickActionsPanel(Color color) {
        int buttonCount = currentUser.isAdmin() ? 3 : 2;
        JPanel panel = new JPanel(new GridLayout(1, buttonCount, 15, 15));
        panel.setBorder(BorderFactory.createTitledBorder("⚡ Quick Actions"));
        panel.setBackground(Color.WHITE);
        
        if (currentUser.isAdmin()) {
            // أزرار ADMIN
            panel.add(createActionButton("📝 Create Quiz", color, "Create new quiz", "create"));
            panel.add(createActionButton("👥 Manage Users", color, "Manage system users", "users"));
            panel.add(createActionButton("📊 View Reports", color, "System reports", "reports"));
        } else {
            // أزرار STUDENT
            panel.add(createActionButton("📋 Take Quiz", color, "Take available quiz", "take"));
            panel.add(createActionButton("📈 View Results", color, "Your quiz results", "results"));
        }
        
        return panel;
    }
    
    private JButton createActionButton(String text, Color color, String tooltip, String action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setToolTipText(tooltip);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        
        button.addActionListener(e -> {
            switch (action) {
                case "create":
                    createQuiz();
                    break;
                case "users":
                    manageUsers();
                    break;
                case "reports":
                    viewResults();
                    break;
                case "take":
                    takeQuiz();
                    break;
                case "results":
                    viewResults();
                    break;
            }
        });
        
        return button;
    }
    
    // Methods for actions
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            dispose(); // إغلاق النافذة الحالية
            new LoginFrame().setVisible(true); // فتح نافذة تسجيل الدخول
        }
    }
    
    private void createQuiz() {
        if (currentUser.isAdmin()) {
            JOptionPane.showMessageDialog(this,
                "📝 CREATE QUIZ PANEL\n\n" +
                "As an ADMIN, you can create quizzes for students.\n\n" +
                "Features:\n" +
                "• Add multiple choice questions\n" +
                "• Set time limits\n" +
                "• Define scoring system\n" +
                "• Assign to students\n\n" +
                "This feature is available for ADMIN only.",
                "Create Quiz", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                "🚫 Access Denied!\n\n" +
                "Only ADMIN users can create quizzes.\n" +
                "Please contact your system administrator.",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void takeQuiz() {
        if (currentUser.isAdmin()) {
            JOptionPane.showMessageDialog(this,
                "📋 ADMIN: VIEW QUIZZES\n\n" +
                "Available Quizzes (for students):\n" +
                "1. Java Basics (30 min)\n" +
                "2. Math Fundamentals (45 min)\n" +
                "3. English Grammar (60 min)\n\n" +
                "As ADMIN, you can preview quizzes\n" +
                "but cannot take them for scoring.",
                "View Quizzes", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                "📋 TAKE QUIZ\n\n" +
                "Available Quizzes:\n" +
                "1. Java Basics (30 min) - Score: 85%\n" +
                "2. Math Fundamentals (45 min) - Not taken\n" +
                "3. English Grammar (60 min) - Score: 78%\n\n" +
                "Select a quiz to start...",
                "Take Quiz", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void viewResults() {
        if (currentUser.isAdmin()) {
            JOptionPane.showMessageDialog(this,
                "📊 SYSTEM REPORTS\n\n" +
                "Overall Statistics:\n" +
                "• Total Quizzes: 15\n" +
                "• Active Students: 8\n" +
                "• Average Score: 76%\n" +
                "• Completion Rate: 85%\n\n" +
                "Student Performance:\n" +
                "1. Ahmed (Student) - 92%\n" +
                "2. Sara (Student) - 88%\n" +
                "3. Ali (Student) - 85%\n\n" +
                "System Status: ✅ Optimal",
                "System Reports", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                "📈 YOUR RESULTS\n\n" +
                "Performance Summary:\n" +
                "• Java Basics: 85% (Completed)\n" +
                "• Math Fundamentals: Not taken\n" +
                "• English Grammar: 78% (Completed)\n" +
                "• Science Quiz: 90% (Completed)\n\n" +
                "Overall Metrics:\n" +
                "• Average Score: 86%\n" +
                "• Class Rank: #3\n" +
                "• Progress: 80% complete\n\n" +
                "Keep up the good work!",
                "Your Results", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void manageUsers() {
        if (currentUser.isAdmin()) {
            JOptionPane.showMessageDialog(this,
                "👥 USER MANAGEMENT\n\n" +
                "Current Users in System:\n" +
                "1. admin (ADMIN) - Active\n" +
                "2. student (STUDENT) - Active\n" +
                "3. ahmed (STUDENT) - Active\n" +
                "4. sara (STUDENT) - Active\n" +
                "5. ali (STUDENT) - Active\n\n" +
                "Admin Functions:\n" +
                "• Add new students\n" +
                "• Reset passwords\n" +
                "• View activity logs\n" +
                "• Manage permissions",
                "Manage Users", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void systemStats() {
        if (currentUser.isAdmin()) {
            JOptionPane.showMessageDialog(this,
                "📈 SYSTEM STATISTICS\n\n" +
                "Performance Overview:\n" +
                "• System Uptime: 99.8%\n" +
                "• Database Size: 2.3 GB\n" +
                "• Active Sessions: 3\n" +
                "• Quizzes Created: 15\n" +
                "• Total Attempts: 120\n" +
                "• Average Time per Quiz: 25 min\n\n" +
                "Resource Usage:\n" +
                "• CPU: 15%\n" +
                "• Memory: 45%\n" +
                "• Storage: 65%\n\n" +
                "Status: ✅ All systems operational",
                "System Statistics", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    // دالة مساعدة للـ LoginFrame
    public static void openForUser(User user) {
        SwingUtilities.invokeLater(() -> {
            RoleBasedFrame frame = new RoleBasedFrame(user);
            frame.setVisible(true);
        });
    }
}
