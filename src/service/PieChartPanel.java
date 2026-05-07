package service;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.JDBCConnection;

public class PieChartPanel extends JPanel {

    int users;
    int questions;
    int scores;

    public PieChartPanel() {

        setBackground(new Color(25, 25, 25));
        setLayout(new BorderLayout());

        loadData();
    }

    void loadData() {

        users = getCount("SELECT COUNT(*) FROM profile1");
        questions = getCount("SELECT COUNT(*) FROM questions");
        scores = getMax("SELECT MAX(score) FROM leaderboard");

        repaint();
    }

    int getCount(String q) {
        try {
            Connection con = JDBCConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(q);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    int getMax(String q) {
        try {
            Connection con = JDBCConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(q);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int total = users + questions + scores;

        if (total == 0) return;

        int startAngle = 0;

        // ================= USERS SLICE =================
        int userAngle = (int) ((users * 360.0) / total);
        g2.setColor(new Color(0, 173, 181));
        g2.fillArc(200, 100, 300, 300, startAngle, userAngle);
        startAngle += userAngle;

        // ================= QUESTIONS SLICE =================
        int qAngle = (int) ((questions * 360.0) / total);
        g2.setColor(new Color(255, 165, 0));
        g2.fillArc(200, 100, 300, 300, startAngle, qAngle);
        startAngle += qAngle;

        // ================= SCORE SLICE =================
        int sAngle = 360 - startAngle;
        g2.setColor(new Color(0, 255, 127));
        g2.fillArc(200, 100, 300, 300, startAngle, sAngle);

        // ================= TITLE =================
        g2.setFont(new Font("Segoe UI", Font.BOLD, 20));
        g2.setColor(Color.WHITE);
        g2.drawString("📊 Pie Chart Analytics", 220, 60);

        // ================= LEGEND =================
        g2.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        g2.setColor(new Color(0, 173, 181));
        g2.fillRect(520, 150, 15, 15);
        g2.setColor(Color.WHITE);
        g2.drawString("Users", 540, 163);

        g2.setColor(new Color(255, 165, 0));
        g2.fillRect(520, 180, 15, 15);
        g2.setColor(Color.WHITE);
        g2.drawString("Questions", 540, 193);

        g2.setColor(new Color(0, 255, 127));
        g2.fillRect(520, 210, 15, 15);
        g2.setColor(Color.WHITE);
        g2.drawString("Top Score", 540, 223);
    }
}