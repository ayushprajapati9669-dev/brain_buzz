package service;

import javax.swing.*;
import db.JDBCConnection;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;

public class QuizScreen extends JFrame implements ActionListener {

    String userName, difficulty, category;

    JLabel question, timerLabel;
    JRadioButton op1, op2, op3, op4;
    ButtonGroup bg;
    JButton next;
    int qIndex = 0, score = 0, totalMarks = 0, correctCount = 0;
    Timer timer;
    int timeLeft;

    ArrayList<String> questions = new ArrayList<>();
    ArrayList<String[]> options = new ArrayList<>();
    ArrayList<Integer> answers = new ArrayList<>();

    // 🔥 LOAD FROM DB
    void loadFromDB() {
        try {
            Connection con = JDBCConnection.getConnection();

            String query = "SELECT * FROM questions WHERE difficulty=? AND category=? ORDER BY RAND() LIMIT 5";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, difficulty);
            ps.setString(2, category);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                questions.add(rs.getString("question"));

                String[] ops = {
                        rs.getString("op1"),
                        rs.getString("op2"),
                        rs.getString("op3"),
                        rs.getString("op4")
                };

                options.add(ops);
                answers.add(rs.getInt("answer"));
            }

            // 🔥 totalMarks calculate
            for (int i = 0; i < questions.size(); i++) {
                if (difficulty.equals("easy")) totalMarks += 1;
                else if (difficulty.equals("medium")) totalMarks += 2;
                else totalMarks += 3;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 CONSTRUCTOR
    public QuizScreen(String userName, String difficulty, String category) {

        this.userName = userName;
        this.difficulty = difficulty;
        this.category = category;

        setTitle("Quiz - " + difficulty + " | " + category);
        setLayout(new GridLayout(7, 1, 10, 10));

        timeLeft = difficulty.equals("easy") ? 15 : difficulty.equals("medium") ? 10 : 7;

        timerLabel = new JLabel("Time: " + timeLeft, JLabel.RIGHT);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 20));

        question = new JLabel();
        question.setFont(new Font("Arial", Font.BOLD, 16));

        op1 = new JRadioButton();
        op2 = new JRadioButton();
        op3 = new JRadioButton();
        op4 = new JRadioButton();

        bg = new ButtonGroup();
        bg.add(op1); bg.add(op2); bg.add(op3); bg.add(op4);

        next = new JButton("Next");
        next.addActionListener(this);

        add(timerLabel); 
        add(question);
        add(op1); 
        add(op2); 
        add(op3); 
        add(op4);
        add(next);

        loadFromDB();

        if (questions.size() == 0) {
            JOptionPane.showMessageDialog(this, "No Questions Found!");
            dispose();
            return;
        }

        loadQuestion();

        setSize(500, 350);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 🔥 TIMER
    void startTimer() {
        if (timer != null) timer.stop();

        timeLeft = difficulty.equals("easy") ? 15 : difficulty.equals("medium") ? 10 : 7;

        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time: " + timeLeft);

            if (timeLeft <= 3) {
                timerLabel.setForeground(Color.RED);
            }

            if (timeLeft <= 0) {
                timer.stop();
                nextQuestion();
            }
        });

        timer.start();
    }

    // 🔥 LOAD QUESTION
    void loadQuestion() {

        question.setText((qIndex + 1) + ". " + questions.get(qIndex));

        String[] ops = options.get(qIndex);

        op1.setText(ops[0]);
        op2.setText(ops[1]);
        op3.setText(ops[2]);
        op4.setText(ops[3]);

        bg.clearSelection();

        timerLabel.setForeground(Color.BLACK);

        startTimer();
    }

    // 🔥 NEXT QUESTION
    void nextQuestion() {
        qIndex++;

        if (qIndex < questions.size()) {
            loadQuestion();
        } else {
            finishQuiz();
        }
    }

    // 🔥 BUTTON CLICK
    public void actionPerformed(ActionEvent e) {

        if (timer != null) timer.stop();

        int selected = op1.isSelected() ? 0 :
                       op2.isSelected() ? 1 :
                       op3.isSelected() ? 2 :
                       op4.isSelected() ? 3 : -1;

        // 🔥 Score calculation
        if (selected == answers.get(qIndex)) {

            correctCount++; // 🔥 ye line hona chahiye

            if(difficulty.equals("easy")) score += 1;
            else if(difficulty.equals("medium")) score += 2;
            else score += 3;
        }

        nextQuestion();
    }

    // 🔥 FINISH QUIZ
    void finishQuiz() {

    	new ResultScreen(userName, score, totalMarks, correctCount, questions.size(), difficulty, category);
        try {
            Connection con = JDBCConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "REPLACE INTO leaderboard VALUES (?, ?)"
            );

            ps.setString(1, userName);
            ps.setInt(2, score);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        dispose();
    }
}