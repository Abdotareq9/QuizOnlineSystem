
package com.mycompany.quizonlinesystem;

import gui.LoginFrame;



public class QuizOnlineSystem {

    public static void main(String[] args) {
        System.out.println("Starting Online Quiz System...");
        
        javax.swing.SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}

      

    
    

