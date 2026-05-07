package service;

import javax.swing.*;
import java.awt.*;

public class QuizHome extends JFrame {

    String userName;
    String difficulty = null;

    public QuizHome(String userName) {

        this.userName = userName;

        setTitle("Welcome - " + userName);
        setLayout(new GridLayout(3,1,10,10));

        JLabel title = new JLabel("BrainBuzz Quiz Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        // 🔥 Difficulty Panel
        JPanel diffPanel = new JPanel();
        JButton easy = new JButton("Easy");
        JButton medium = new JButton("Medium");
        JButton hard = new JButton("Hard");

        easy.addActionListener(e -> difficulty = "easy");
        medium.addActionListener(e -> difficulty = "medium");
        hard.addActionListener(e -> difficulty = "hard");

        diffPanel.add(easy);
        diffPanel.add(medium);
        diffPanel.add(hard);

        // 🔥 Category Panel
        JPanel catPanel = new JPanel();

        JButton cBtn = new JButton("C");
        JButton cppBtn = new JButton("C++");
        JButton javaBtn = new JButton("Java");

        cBtn.addActionListener(e -> startQuiz("C"));
        cppBtn.addActionListener(e -> startQuiz("C++"));
        javaBtn.addActionListener(e -> startQuiz("Java"));

        catPanel.add(cBtn);
        catPanel.add(cppBtn);
        catPanel.add(javaBtn);

        add(title);
        add(diffPanel);
        add(catPanel);

        setSize(400,300);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    void startQuiz(String category){
        if(difficulty == null){
            JOptionPane.showMessageDialog(this, "Please select difficulty!");
            return;
        }

        new QuizScreen(userName, difficulty, category);
        dispose();
    }
}