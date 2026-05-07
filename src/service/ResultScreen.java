package service;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ResultScreen extends JFrame implements ActionListener {

    String userName, difficulty, category;
    JButton playAgain, exit, leaderboardBtn;

    public ResultScreen(String userName, int score, int totalMarks,
                        int correctCount, int totalQuestions,
                        String difficulty, String category) {

        this.userName = userName;
        this.difficulty = difficulty;
        this.category = category;

        setTitle("Quiz Result");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ================= MAIN WRAPPER =================
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(new Color(245, 247, 250)); // light bg

        // ================= CARD PANEL =================
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        card.setPreferredSize(new Dimension(380, 480));

        // ================= TITLE =================
        JLabel title = new JLabel("Quiz Completed!");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createRigidArea(new Dimension(0, 15)));

        // ================= INFO =================
        card.add(centerLabel("Player: " + userName));
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        card.add(centerLabel("Difficulty: " + difficulty + " | Category: " + category));
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        // ================= SCORE =================
        JLabel scoreLabel = new JLabel("Score: " + score + " / " + totalMarks);
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(scoreLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        int percent = (score * 100) / totalMarks;

        JLabel percentLabel = centerLabel("Percentage: " + percent + "%");
        card.add(percentLabel);

        // ================= PROGRESS BAR =================
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(percent);
        bar.setStringPainted(true);
        bar.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(bar);
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        // ================= ANALYSIS =================
        int wrong = totalQuestions - correctCount;

        card.add(centerLabel("Correct: " + correctCount + " | Wrong: " + wrong));
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        // ================= FEEDBACK =================
        JLabel feedback = new JLabel(getFeedback(percent));
        feedback.setFont(new Font("Segoe UI", Font.BOLD, 15));
        feedback.setForeground(getFeedbackColor(percent));
        feedback.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(feedback);
        card.add(Box.createRigidArea(new Dimension(0, 25)));

        // ================= BUTTON PANEL =================
        JPanel btnPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        btnPanel.setBackground(Color.WHITE);

        playAgain = new JButton("Play Again");
        leaderboardBtn = new JButton("Leaderboard");
        exit = new JButton("Exit");

        styleButton(playAgain);
        styleButton(leaderboardBtn);
        styleButton(exit);

        playAgain.addActionListener(this);
        exit.addActionListener(this);
        leaderboardBtn.addActionListener(e -> new Leaderboard());

        btnPanel.add(playAgain);
        btnPanel.add(leaderboardBtn);
        btnPanel.add(exit);

        card.add(btnPanel);

        // ================= ADD =================
        wrapper.add(card);
        add(wrapper);

        setVisible(true);
    }

    // ================= HELPERS =================
    JLabel centerLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    String getFeedback(int percent) {
        if (percent >= 80) return "Excellent Performance!";
        else if (percent >= 50) return "Good Job!";
        else return "Keep Practicing!";
    }

    Color getFeedbackColor(int percent) {
        if (percent >= 80) return new Color(0, 150, 0);
        else if (percent >= 50) return new Color(255, 140, 0);
        else return Color.RED;
    }

    void styleButton(JButton b) {
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBackground(new Color(0, 123, 255));
        b.setForeground(Color.WHITE);
    }

    // ================= ACTION =================
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == playAgain) {
            new QuizScreen(userName, difficulty, category);
            dispose();
        }

        if (e.getSource() == exit) {
            System.exit(0);
        }
    }
}