
package service;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import db.JDBCConnection;

public class QuestionManagerPanel extends JPanel {

    JTable table;
    DefaultTableModel model;
    JTextField searchField;

    public QuestionManagerPanel() {

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ================= TOP PANEL =================
        JPanel top = new JPanel(new BorderLayout());
        top.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(200,30));

        JButton searchBtn = new JButton("Search");
        JButton resetBtn = new JButton("Reset");

        top.add(searchField, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.add(searchBtn);
        btnPanel.add(resetBtn);

        top.add(btnPanel, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);

        // ================= TABLE =================
        String[] cols = {"ID","Question","Option1","Option2","Option3","Option4","Answer","Difficulty","Category"};
        model = new DefaultTableModel(cols,0);

        table = new JTable(model);
        table.setRowHeight(25);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ================= BOTTOM BUTTONS =================
        JPanel bottom = new JPanel();

        JButton deleteBtn = new JButton("Delete");
        JButton editBtn = new JButton("Edit");

        bottom.add(editBtn);
        bottom.add(deleteBtn);

        add(bottom, BorderLayout.SOUTH);

        // ================= LOAD DATA =================
        loadData("");

        // ================= ACTIONS =================
        searchBtn.addActionListener(e -> loadData(searchField.getText()));
        
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                loadData(searchField.getText());
            }
        });
        
        resetBtn.addActionListener(e -> {
            searchField.setText("");
            loadData("");
        });

        deleteBtn.addActionListener(e -> deleteQuestion());
        editBtn.addActionListener(e -> editQuestion());
    }

    // ================= LOAD =================

    void loadData(String keyword) {

        model.setRowCount(0);

        try {
            Connection con = JDBCConnection.getConnection();

            String q = "SELECT * FROM questions WHERE LOWER(question) LIKE ?";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, "%" + keyword.trim().toLowerCase() + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("question"),
                        rs.getString("op1"),
                        rs.getString("op2"),
                        rs.getString("op3"),
                        rs.getString("op4"),
                        rs.getInt("answer"),
                        rs.getString("difficulty"),
                        rs.getString("category")
                });
            }

            // 🔥 IMPORTANT: refresh UI
            model.fireTableDataChanged();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ================= DELETE =================
    void deleteQuestion(){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select a row!");
            return;
        }

        int id = (int) model.getValueAt(row,0);

        try {
            Connection con = JDBCConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM questions WHERE id=?"
            );
            ps.setInt(1,id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Deleted!");
            loadData("");

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    // ================= EDIT =================
    void editQuestion(){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select a row!");
            return;
        }

        int id = (int) model.getValueAt(row,0);

        String question = (String) model.getValueAt(row,1);
        String op1 = (String) model.getValueAt(row,2);
        String op2 = (String) model.getValueAt(row,3);
        String op3 = (String) model.getValueAt(row,4);
        String op4 = (String) model.getValueAt(row,5);
        int answer = (int) model.getValueAt(row,6);

        // dialog
        JTextField qField = new JTextField(question);
        JTextField o1 = new JTextField(op1);
        JTextField o2 = new JTextField(op2);
        JTextField o3 = new JTextField(op3);
        JTextField o4 = new JTextField(op4);

        JComboBox<String> ansBox = new JComboBox<>(new String[]{"0","1","2","3"});
        ansBox.setSelectedIndex(answer);

        JPanel panel = new JPanel(new GridLayout(6,2));
        panel.add(new JLabel("Question")); panel.add(qField);
        panel.add(new JLabel("Op1")); panel.add(o1);
        panel.add(new JLabel("Op2")); panel.add(o2);
        panel.add(new JLabel("Op3")); panel.add(o3);
        panel.add(new JLabel("Op4")); panel.add(o4);
        panel.add(new JLabel("Answer")); panel.add(ansBox);

        int result = JOptionPane.showConfirmDialog(this, panel, "Edit Question",
                JOptionPane.OK_CANCEL_OPTION);

        if(result == JOptionPane.OK_OPTION){

            try {
                Connection con = JDBCConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(
                        "UPDATE questions SET question=?, op1=?, op2=?, op3=?, op4=?, answer=? WHERE id=?"
                );

                ps.setString(1,qField.getText());
                ps.setString(2,o1.getText());
                ps.setString(3,o2.getText());
                ps.setString(4,o3.getText());
                ps.setString(5,o4.getText());
                ps.setInt(6,Integer.parseInt(ansBox.getSelectedItem().toString()));
                ps.setInt(7,id);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,"Updated!");
                loadData("");

            } catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}