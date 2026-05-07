package service;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import db.JDBCConnection;

public class UserListPanel extends JPanel {

    JTable table;
    DefaultTableModel model;

    public UserListPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(30,30,30));

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Username");
        model.addColumn("Email");

        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        JLabel title = new JLabel("Registered Users", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        add(title, BorderLayout.NORTH);

        loadUsers();
    }

    void loadUsers() {
        try {
            Connection con = JDBCConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT user, email FROM profile1"
            );

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getString(1),
                    rs.getString(2)
                });
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}