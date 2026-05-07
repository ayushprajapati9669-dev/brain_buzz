package service;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.JDBCConnection;

public class AdminDashboard extends JFrame {

    CardLayout cl;
    JPanel mainPanel;

    public AdminDashboard() {

        setTitle("BrainBuzz Admin Dashboard");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        cl = new CardLayout();
        mainPanel = new JPanel(cl);

        mainPanel.add(createHome(), "home");
        mainPanel.add(new AdminPanel(), "add");
        mainPanel.add(new UserListPanel(), "users");
        mainPanel.add(new AnalyticsPane(), "analytics");
        mainPanel.add(new PieChartPanel(), "pie");
        mainPanel.add(new QuestionManagerPanel(), "manage");
        add(buildSidebar(), BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // ================= SIDEBAR =================
    JPanel buildSidebar() {

        JPanel side = new JPanel(new GridLayout(7, 1, 10, 10));
        side.setPreferredSize(new Dimension(220, 0));
        side.setBackground(new Color(18, 18, 18));
        side.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton home = btn("🏠 Home");
        JButton addQ = btn("➕ Add Question");
        JButton users = btn("👥 Users");
        JButton analytics = btn("📊 Analytics");
        JButton pie = btn("🥧 Pie Chart");
        JButton refresh = btn("🔄 Refresh");
        JButton logout = btn("🚪 Logout");

        home.addActionListener(e -> cl.show(mainPanel, "home"));
        addQ.addActionListener(e -> cl.show(mainPanel, "add"));
        users.addActionListener(e -> cl.show(mainPanel, "users"));
        analytics.addActionListener(e -> cl.show(mainPanel, "analytics"));
        pie.addActionListener(e -> cl.show(mainPanel, "pie"));

        refresh.addActionListener(e -> refreshDashboard());

        logout.addActionListener(e -> {
            dispose();
            new AuthUI();
        });
        JButton manage = btn("🛠 Manage Questions");

        manage.addActionListener(e -> cl.show(mainPanel, "manage"));

       
        side.add(home);
        side.add(addQ);
        side.add(users);
        side.add(analytics);
        side.add(pie);
        side.add(refresh);
        side.add(manage);
        side.add(logout);

        return side;
    }

    JButton btn(String text) {

        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(30, 30, 30));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(0, 173, 181));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(30, 30, 30));
            }
        });

        return b;
    }

    // ================= HOME =================
    JPanel createHome() {

        JPanel panel = new JPanel(new GridLayout(2, 2, 25, 25));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.setBackground(new Color(25, 25, 25));

        panel.add(card("👤 Total Users",
                String.valueOf(getCount("SELECT COUNT(*) FROM profile1"))));

        panel.add(card("❓ Questions",
                String.valueOf(getCount("SELECT COUNT(*) FROM questions"))));

        panel.add(card("🏆 Top Score",
                String.valueOf(getMax("SELECT MAX(score) FROM leaderboard"))));

        panel.add(card("⚡ System Status", "ACTIVE"));

        return panel;
    }

    // ================= CARD =================
    JPanel card(String title, String value) {

        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(35, 35, 35));
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 173, 181), 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel t = new JLabel(title, JLabel.CENTER);
        t.setForeground(Color.WHITE);
        t.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel v = new JLabel(value, JLabel.CENTER);
        v.setForeground(new Color(0, 200, 255));
        v.setFont(new Font("Segoe UI", Font.BOLD, 28));

        p.add(t, BorderLayout.NORTH);
        p.add(v, BorderLayout.CENTER);

        return p;
    }

    // ================= REFRESH =================
    void refreshDashboard() {

        mainPanel.removeAll();

        mainPanel.add(createHome(), "home");
        mainPanel.add(new AdminPanel(), "add");
        mainPanel.add(new UserListPanel(), "users");
        mainPanel.add(new AnalyticsPane(), "analytics");
        mainPanel.add(new PieChartPanel(), "pie");

        cl.show(mainPanel, "home");

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // ================= DB =================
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
}