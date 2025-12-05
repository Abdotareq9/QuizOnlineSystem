package gui;

import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {
    
    public MainGUI() {
        // إعدادات النافذة الأساسية
        setTitle("Online Quiz System - Design Patterns Project");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // إنشاء لوحة رئيسية
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // العنوان
        JLabel titleLabel = new JLabel("🎯 Online Quiz System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(new Color(0, 100, 200));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        // لوحة الأزرار
        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        buttonPanel.setBackground(new Color(240, 240, 240));
        
        // إنشاء أزرار ملونة
        JButton btnSingleton = createStyledButton("1. Singleton Pattern", new Color(70, 130, 180));
        JButton btnFactory = createStyledButton("2. Factory Pattern", new Color(60, 179, 113));
        JButton btnBuilder = createStyledButton("3. Builder Pattern", new Color(255, 140, 0));
        JButton btnPrototype = createStyledButton("4. Prototype Pattern", new Color(186, 85, 211));
        JButton btnExit = createStyledButton("Exit System", new Color(220, 20, 60));
        
        // إضافة Listeners للأزرار
        btnSingleton.addActionListener(e -> showPatternInfo("Singleton Pattern", 
            "يضمن وجود نسخة واحدة فقط من الكلاس\n\n" +
            "مثال: QuizManager - مدير واحد لكل الاختبارات\n" +
            "مثال: ScoreManager - مدير واحد لكل الدرجات\n" +
            "يمنع التضارب ويحافظ على الاتساق"));
        
        btnFactory.addActionListener(e -> showPatternInfo("Factory Pattern",
            "ينشئ كائنات دون تحديد الفئة الدقيقة\n\n" +
            "مثال: QuestionFactory - ينشئ أنواع مختلفة من الأسئلة\n" +
            "مثال: UserFactory - ينشئ أدوار مختلفة من المستخدمين\n" +
            "يجعل الكود مرنًا وقابل للتوسعة"));
        
        btnBuilder.addActionListener(e -> showPatternInfo("Builder Pattern",
            "يبنى الكائنات المعقدة خطوة بخطوة\n\n" +
            "مثال: QuizBuilder - يبنى الاختبارات مع أسئلتها\n" +
            "يجعل بناء الكائنات المعقدة سهلاً ومنظماً\n" +
            "يتحقق من صحة البيانات قبل البناء"));
        
        btnPrototype.addActionListener(e -> showPatternInfo("Prototype Pattern",
            "ينسخ الكائنات الموجودة بدلاً من إنشاء جديدة\n\n" +
            "مثال: QuizPrototype - يستنسخ الاختبارات بسرعة\n" +
            "يوفق الوقت والموارد\n" +
            "مفيد لإنشاء Templates واستنساخها"));
        
        btnExit.addActionListener(e -> System.exit(0));
        
        // إضافة الأزرار للوحة
        buttonPanel.add(btnSingleton);
        buttonPanel.add(btnFactory);
        buttonPanel.add(btnBuilder);
        buttonPanel.add(btnPrototype);
        buttonPanel.add(btnExit);
        
        // معلومات المشروع
        JLabel infoLabel = new JLabel(
            "<html><center>"
            + "<b>مشروع أنماط التصميم (Design Patterns)</b><br>"
            + "تم تنفيذ 4 أنماط تصميم في نظام إدارة الاختبارات<br>"
            + "مع قاعدة بيانات SQLite وواجهة مستخدم رسومية"
            + "</center></html>", 
            SwingConstants.CENTER
        );
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        infoLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // إضافة المكونات للوحة الرئيسية
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(infoLabel, BorderLayout.SOUTH);
        
        // إضافة القائمة
        createMenuBar();
        
        // إضافة اللوحة للنافذة
        add(mainPanel);
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // تأثير عند المرور بالفأرة
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // قائمة File
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        // قائمة Patterns
        JMenu patternsMenu = new JMenu("Patterns");
        JMenuItem allPatternsItem = new JMenuItem("Show All Patterns");
        allPatternsItem.addActionListener(e -> showAllPatterns());
        patternsMenu.add(allPatternsItem);
        
        // قائمة Help
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(patternsMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void showPatternInfo(String title, String message) {
        JTextArea textArea = new JTextArea(message);
        textArea.setEditable(false);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 200));
        
        JOptionPane.showMessageDialog(this, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showAllPatterns() {
        String allPatterns = 
            "🎯 الأنماط الأربعة المستخدمة:\n\n" +
            "1. Singleton Pattern (النمط الفريد)\n" +
            "   - QuizManager: يدير جميع الاختبارات\n" +
            "   - ScoreManager: يدير جميع الدرجات\n" +
            "   - DatabaseConnection: اتصال واحد مع قاعدة البيانات\n\n" +
            
            "2. Factory Pattern (نمط المصنع)\n" +
            "   - QuestionFactory: ينشئ أنواع مختلفة من الأسئلة\n" +
            "   - UserFactory: ينشئ أدوار مختلفة من المستخدمين\n\n" +
            
            "3. Builder Pattern (نمط البناء)\n" +
            "   - QuizBuilder: يبني الاختبارات خطوة بخطوة\n" +
            "   - QuestionBuilder: يبني الأسئلة مع خياراتها\n\n" +
            
            "4. Prototype Pattern (نمط النسخ)\n" +
            "   - QuizPrototype: يستنسخ الاختبارات بسرعة\n" +
            "   - يمكن تعديل النسخة دون التأثير على الأصل";
        
        JOptionPane.showMessageDialog(this, allPatterns, "All Design Patterns", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showAbout() {
        String about = 
            "📚 Online Quiz System\n\n" +
            "مشروع أنماط التصميم (Design Patterns)\n" +
            "تم تنفيذ 4 أنماط تصميم:\n" +
            "- Singleton Pattern\n" +
            "- Factory Pattern\n" +
            "- Builder Pattern\n" +
            "- Prototype Pattern\n\n" +
            "مع قاعدة بيانات SQLite\n" +
            "وواجهة مستخدم رسومية باستخدام Swing\n\n" +
            "👨‍💻 للاستخدام التعليمي";
        
        JOptionPane.showMessageDialog(this, about, "About", JOptionPane.INFORMATION_MESSAGE);
    }
}