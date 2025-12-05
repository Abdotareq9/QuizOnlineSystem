
package gui;


import models.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class MainFrame extends JFrame {
    private User currentUser;
    
    public MainFrame(User user) {
        this.currentUser = user;
        initComponents();
    }
    
    private void initComponents() {
        // العنوان حسب الرول
        String title = currentUser.isAdmin() ? 
                      "Online Quiz System - Admin Panel 👑" : 
                      "Online Quiz System - Student Panel 👨‍🎓";
        
        setTitle(title);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        // إنشاء القوائم البسيطة
        createMenuBar();
        
        // إنشاء المحتوى الرئيسي
        createMainContent();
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
        
        // Quiz Menu (حسب الرول)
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
        
        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);
        
        // User Info
        String roleIcon = currentUser.isAdmin() ? "👑" : "👨‍🎓";
        JLabel userLabel = new JLabel(roleIcon + " " + currentUser.getUsername());
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        
        // إضافة القوائم
        menuBar.add(fileMenu);
        menuBar.add(quizMenu);
        menuBar.add(helpMenu);
        menuBar.add(Box.createHorizontalGlue());
        menuBar.add(userLabel);
        
        setJMenuBar(menuBar);
    }
    
    private void createMainContent() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // تحديد الألوان حسب الرول
        Color bgColor = currentUser.isAdmin() ? 
                       new Color(255, 245, 245) : // أحمر فاتح للمسؤول
                       new Color(240, 248, 255);   // أزرق فاتح للطالب
        
        Color primaryColor = currentUser.isAdmin() ? 
                            new Color(220, 20, 60) : // أحمر
                            new Color(70, 130, 180); // أزرق
        
        mainPanel.setBackground(bgColor);
        
        // رسالة ترحيب
        String roleIcon = currentUser.isAdmin() ? "👑" : "👨‍🎓";
        String roleTitle = currentUser.isAdmin() ? "System Administrator" : "Student";
        String permissions = currentUser.isAdmin() ? 
                            "Full system control • Create quizzes • Manage users" : 
                            "Take quizzes • View results • Track progress";
        
        String welcomeMessage = 
            "<html><center>" +
            "<h1 style='color:" + toHex(primaryColor) + ";'>" + roleIcon + " Welcome, " + currentUser.getUsername() + "!</h1>" +
            "<h2 style='color:#555555;'>" + roleTitle + "</h2>" +
            "<h3 style='color:#777777;'>" + permissions + "</h3>" +
            "</center></html>";
        
        JLabel welcomeLabel = new JLabel(welcomeMessage, SwingConstants.CENTER);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 40, 0));
        
        // لوحة الإحصائيات
        JPanel statsPanel = createStatsPanel(primaryColor);
        
        // لوحة المهام الرئيسية
        JPanel actionsPanel = createActionsPanel(primaryColor);
        
        // إضافة المكونات
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
        mainPanel.add(statsPanel, BorderLayout.CENTER);
        mainPanel.add(actionsPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
    }
    
    private String toHex(Color color) {
        return String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
    }
    
    private JPanel createStatsPanel(Color color) {
        JPanel panel = new JPanel(new GridLayout(2, 3, 15, 15));
        panel.setBorder(BorderFactory.createTitledBorder("📊 Dashboard"));
        panel.setBackground(Color.WHITE);
        
        // إحصائيات مختلفة حسب الرول
        String[][] stats;
        
        if (currentUser.isAdmin()) {
            stats = new String[][]{
                {"Total Quizzes", "15"},
                {"Active Users", "8"},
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
            statPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            
            JLabel nameLabel = new JLabel(stat[0], SwingConstants.CENTER);
            nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            nameLabel.setForeground(Color.DARK_GRAY);
            
            JLabel valueLabel = new JLabel(stat[1], SwingConstants.CENTER);
            valueLabel.setFont(new Font("Arial", Font.BOLD, 18));
            valueLabel.setForeground(color);
            
            statPanel.add(nameLabel, BorderLayout.NORTH);
            statPanel.add(valueLabel, BorderLayout.CENTER);
            panel.add(statPanel);
        }
        
        return panel;
    }
    
    private JPanel createActionsPanel(Color color) {
        int buttonCount = currentUser.isAdmin() ? 4 : 2;
        JPanel panel = new JPanel(new GridLayout(1, buttonCount, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        panel.setBackground(new Color(240, 248, 255));
        
        if (currentUser.isAdmin()) {
            // أزرار ADMIN
            panel.add(createActionButton("📝 Create Quiz", color, "Create new quiz"));
            panel.add(createActionButton("👥 Manage Users", color, "Manage system users"));
            panel.add(createActionButton("📊 View Reports", color, "System reports"));
            panel.add(createActionButton("⚙ Settings", color, "System settings"));
        } else {
            // أزرار STUDENT
            panel.add(createActionButton("📋 Take Quiz", color, "Take available quiz"));
            panel.add(createActionButton("📈 View Results", color, "Your quiz results"));
        }
        
        return panel;
    }
    
    private JButton createActionButton(String text, Color color, String tooltip) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setToolTipText(tooltip);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        // إضافة Action Listener حسب الزر
        if (text.contains("Create Quiz")) {
            button.addActionListener(e -> createQuiz());
        } else if (text.contains("Manage Users")) {
            button.addActionListener(e -> manageUsers());
        } else if (text.contains("Take Quiz")) {
            button.addActionListener(e -> takeQuiz());
        } else if (text.contains("View Results") || text.contains("View Reports")) {
            button.addActionListener(e -> viewResults());
        } else if (text.contains("Settings")) {
            button.addActionListener(e -> systemSettings());
        }
        
        return button;
    }
    
    // Methods for actions
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }
    
    private void createQuiz() {
        if (currentUser.isAdmin()) {
            JOptionPane.showMessageDialog(this,
                "📝 CREATE NEW QUIZ\n\n" +
                "As an admin, you can:\n" +
                "• Create quizzes for students\n" +
                "• Set questions and answers\n" +
                "• Define time limits\n" +
                "• Configure scoring\n\n" +
                "This feature is available for ADMIN only.",
                "Create Quiz", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void takeQuiz() {
        JOptionPane.showMessageDialog(this,
            "📋 AVAILABLE QUIZZES\n\n" +
            "Select a quiz to take:\n" +
            "1. Java Basics (30 min)\n" +
            "2. Math Fundamentals (45 min)\n" +
            "3. English Grammar (60 min)\n" +
            "4. Science Quiz (40 min)\n\n" +
            "Click on a quiz to start...",
            "Take Quiz", JOptionPane.INFORMATION_MESSAGE);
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
                "Top Performers:\n" +
                "1. Ahmed (92%)\n" +
                "2. Sara (88%)\n" +
                "3. Ali (85%)",
                "System Reports", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                "📈 YOUR RESULTS\n\n" +
                "Quiz History:\n" +
                "• Java Basics: 85%\n" +
                "• Math Fundamentals: 92%\n" +
                "• English Grammar: 78%\n" +
                "• Science Quiz: 90%\n\n" +
                "Overall Average: 86%\n" +
                "Class Rank: #3\n" +
                "Progress: 80% complete",
                "Your Results", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void manageUsers() {
        if (currentUser.isAdmin()) {
            JOptionPane.showMessageDialog(this,
                "👥 USER MANAGEMENT\n\n" +
                "System Users:\n" +
                "1. admin (ADMIN)\n" +
                "2. student (STUDENT)\n" +
                "3. ahmed (STUDENT)\n" +
                "4. sara (STUDENT)\n" +
                "5. ali (STUDENT)\n\n" +
                "As admin, you can:\n" +
                "• Add/Remove users\n" +
                "• Reset passwords\n" +
                "• View user activity\n" +
                "• Manage permissions",
                "Manage Users", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void systemStats() {
        if (currentUser.isAdmin()) {
            JOptionPane.showMessageDialog(this,
                "📈 SYSTEM STATISTICS\n\n" +
                "Performance Metrics:\n" +
                "• Uptime: 99.8%\n" +
                "• Database: 2.3 GB used\n" +
                "• Active Sessions: 3\n" +
                "• Quizzes Created: 15\n" +
                "• Total Attempts: 120\n" +
                "• Average Time: 25 min\n\n" +
                "System Status: ✅ Optimal",
                "System Statistics", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void systemSettings() {
        if (currentUser.isAdmin()) {
            JOptionPane.showMessageDialog(this,
                "⚙ SYSTEM SETTINGS\n\n" +
                "Configuration Options:\n" +
                "• Quiz Settings\n" +
                "• User Permissions\n" +
                "• Database Management\n" +
                "• Security Settings\n" +
                "• Notification Preferences\n\n" +
                "Access restricted to ADMIN only.",
                "System Settings", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void showAbout() {
        String about = 
            "🎓 Online Quiz System v2.0\n\n" +
            "A simplified quiz management system\n" +
            "with two user roles:\n\n" +
            "👑 ADMIN:\n" +
            "• Full system control\n" +
            "• Create and manage quizzes\n" +
            "• Manage all users\n\n" +
            "👨‍🎓 STUDENT:\n" +
            "• Take available quizzes\n" +
            "• View personal results\n" +
            "• Track learning progress\n\n" +
            "Note: TEACHER role has been removed\n" +
            "to simplify the system.";
        
        JOptionPane.showMessageDialog(this, about,
            "About", JOptionPane.INFORMATION_MESSAGE);
        
        
    }
}
