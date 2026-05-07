package service;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.JDBCConnection;

public class AnalyticsPane extends JPanel {

    int userCount;
    int questionCount;
    int topScore;

    public AnalyticsPane() {

        setBackground(new Color(25, 25, 25));
        setLayout(new BorderLayout());

        loadData();
    }

    void loadData() {

        userCount = getCount("SELECT COUNT(*) FROM profile1");
        questionCount = getCount("SELECT COUNT(*) FROM questions");
        topScore = getMax("SELECT MAX(score) FROM leaderboard");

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

        // Background
        g2.setColor(new Color(25, 25, 25));
        g2.fillRect(0, 0, getWidth(), getHeight());

        int baseY = 350;
        int barWidth = 100;

        // ================= USER BAR =================
        g2.setColor(new Color(0, 173, 181));
        g2.fillRect(100, baseY - userCount * 5, barWidth, userCount * 5);
        g2.setColor(Color.WHITE);
        g2.drawString("Users: " + userCount, 100, baseY + 20);

        // ================= QUESTIONS BAR =================
        g2.setColor(new Color(255, 165, 0));
        g2.fillRect(250, baseY - questionCount * 5, barWidth, questionCount * 5);
        g2.setColor(Color.WHITE);
        g2.drawString("Questions: " + questionCount, 250, baseY + 20);

        // ================= TOP SCORE BAR =================
        g2.setColor(new Color(0, 255, 127));
        g2.fillRect(400, baseY - topScore * 5, barWidth, topScore * 5);
        g2.setColor(Color.WHITE);
        g2.drawString("Top Score: " + topScore, 400, baseY + 20);

        // TITLE
        g2.setFont(new Font("Segoe UI", Font.BOLD, 20));
        g2.setColor(Color.WHITE);
        g2.drawString("📊 Analytics Dashboard", 250, 50);
    }
}