package service;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.JDBCConnection;

public class DashboardHome extends JPanel {

    JLabel q, u, e, m, h, t;

    public DashboardHome() {

        setLayout(new GridLayout(2,3,20,20));
        setBackground(new Color(18,20,24));

        q = card("Questions");
        u = card("Users");
        e = card("Easy");
        m = card("Medium");
        h = card("Hard");
        t = card("Top Score");

        add(q); add(u); add(e);
        add(m); add(h); add(t);

        load();
    }

    JLabel card(String text) {
        JLabel l = new JLabel(text, JLabel.CENTER);
        l.setOpaque(true);
        l.setBackground(new Color(30,34,40));
        l.setForeground(Color.WHITE);
        l.setFont(new Font("Arial", Font.BOLD, 16));
        return l;
    }

    void load() {
        try {
            Connection con = JDBCConnection.getConnection();

            q.setText("Questions: " + count(con,"SELECT COUNT(*) FROM questions"));
            u.setText("Users: " + count(con,"SELECT COUNT(*) FROM profile1"));
            e.setText("Easy: " + count(con,"SELECT COUNT(*) FROM questions WHERE difficulty='easy'"));
            m.setText("Medium: " + count(con,"SELECT COUNT(*) FROM questions WHERE difficulty='medium'"));
            h.setText("Hard: " + count(con,"SELECT COUNT(*) FROM questions WHERE difficulty='hard'"));
            t.setText("Top: " + count(con,"SELECT MAX(score) FROM leaderboard"));

        } catch(Exception e){ e.printStackTrace(); }
    }

    int count(Connection con, String sql) throws Exception {
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        if(rs.next()) return rs.getInt(1);
        return 0;
    }
}