
package service;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import db.JDBCConnection;

public class AdminPanel extends JPanel implements ActionListener {

    JTextField question, op1, op2, op3, op4;
    JComboBox<String> answer, difficulty, category;
    JButton add;

    public AdminPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(20,20,20));

        JPanel form = new JPanel(new GridLayout(9,2,12,12));
        form.setBorder(BorderFactory.createEmptyBorder(30,60,30,60));
        form.setBackground(new Color(30,30,30));

        question = new JTextField();
        op1 = new JTextField();
        op2 = new JTextField();
        op3 = new JTextField();
        op4 = new JTextField();

        answer = new JComboBox<>(new String[]{"0","1","2","3"});
        difficulty = new JComboBox<>(new String[]{"easy","medium","hard"});
        category = new JComboBox<>(new String[]{"C","C++","Java"});

        add = new JButton("Add Question");
        style(add);
        add.addActionListener(this);

        form.add(lbl("Question")); form.add(question);
        form.add(lbl("Option 1")); form.add(op1);
        form.add(lbl("Option 2")); form.add(op2);
        form.add(lbl("Option 3")); form.add(op3);
        form.add(lbl("Option 4")); form.add(op4);
        form.add(lbl("Answer")); form.add(answer);
        form.add(lbl("Difficulty")); form.add(difficulty);
        form.add(lbl("Category")); form.add(category);

        form.add(new JLabel()); form.add(add);

        add(form, BorderLayout.CENTER);
    }

    JLabel lbl(String t){
        JLabel l = new JLabel(t);
        l.setForeground(Color.WHITE);
        return l;
    }

    void style(JButton b){
        b.setBackground(new Color(0,173,181));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
    }

    public void actionPerformed(ActionEvent e){

        try {
            Connection con = JDBCConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO questions VALUES (?,?,?,?,?,?,?,?)"
            );

            ps.setString(1, question.getText());
            ps.setString(2, op1.getText());
            ps.setString(3, op2.getText());
            ps.setString(4, op3.getText());
            ps.setString(5, op4.getText());
            ps.setInt(6, Integer.parseInt(answer.getSelectedItem().toString()));
            ps.setString(7, difficulty.getSelectedItem().toString());
            ps.setString(8, category.getSelectedItem().toString());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Added!");

        } catch(Exception ex){ ex.printStackTrace(); }
    }
}