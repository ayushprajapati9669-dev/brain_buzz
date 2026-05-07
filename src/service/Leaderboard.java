package service;

import javax.swing.*;
import javax.swing.table.*;

import db.JDBCConnection;

import java.awt.*;
import java.sql.*;

class Leaderboard extends JFrame {

    JTable table;
    DefaultTableModel model;

    Leaderboard() {

        setTitle("🏆 Leaderboard");

        // Column names
        String[] columns = {"Rank", "User", "Score"};

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.BOLD, 14));
        table.setRowHeight(25);

        // Header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 16));
        header.setBackground(new Color(70, 130, 180));
        header.setForeground(Color.WHITE);
       
        add(new JScrollPane(table));

        loadData();
        
        // add extra features in leaderboard
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int col) {

                Component c = super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, col);

                if(row == 0){
                    c.setBackground(new Color(255, 215, 0)); // gold
                } else {
                    c.setBackground(Color.WHITE);
                }

                return c;
            }
        });
        
        JLabel title = new JLabel("🏆 TOP PLAYERS", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        // end of extra features
        setSize(400, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    void loadData() {
        try {
            Connection con = JDBCConnection.getConnection();

            String query = "SELECT * FROM leaderboard ORDER BY score DESC";
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            int rank = 1;

            while(rs.next()){
                String user = rs.getString(1);
                int score = rs.getInt(2);

                model.addRow(new Object[]{rank, user, score});
                rank++;
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}