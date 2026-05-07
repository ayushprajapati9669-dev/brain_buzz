package service;

import javax.swing.*;
import db.JDBCConnection;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AuthUI extends JFrame implements ActionListener {

    JFrame f;
    CardLayout cl;
    JPanel mainPanel;

    JTextField loginUser;
    JPasswordField loginPass;
    JButton loginBtn, goRegister;

    JTextField regUser, regEmail;
    JPasswordField regPass;
    JButton regBtn, goLogin;

    JLabel result;

    public AuthUI() {

        f = new JFrame("BrainBuzz - Login & Register");

        cl = new CardLayout();
        mainPanel = new JPanel(cl);

        mainPanel.add(createLoginPanel(), "login");
        mainPanel.add(createRegisterPanel(), "register");

        f.add(mainPanel, BorderLayout.CENTER);

        result = new JLabel(" ", JLabel.CENTER);
        result.setFont(new Font("Arial", Font.BOLD, 14));
        f.add(result, BorderLayout.SOUTH);

        f.setSize(450, 400);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // ================= LOGIN PANEL =================
    JPanel createLoginPanel() {

        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        panel.setBackground(new Color(173, 216, 230));

        JLabel title = new JLabel("Login", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        loginUser = new JTextField();
        loginPass = new JPasswordField();

        loginBtn = new JButton("Login");
        goRegister = new JButton("Create Account");

        styleButton(loginBtn);
        styleButton(goRegister);

        loginBtn.addActionListener(this);
        goRegister.addActionListener(this);

        panel.add(title);
        panel.add(new JLabel("Username"));
        panel.add(loginUser);
        panel.add(new JLabel("Password"));
        panel.add(loginPass);
        panel.add(loginBtn);
        panel.add(goRegister);

        return panel;
    }

    // ================= REGISTER PANEL =================
    JPanel createRegisterPanel() {

        JPanel panel = new JPanel(new GridLayout(9, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        panel.setBackground(new Color(255, 228, 181));

        JLabel title = new JLabel("Register", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        regUser = new JTextField();
        regEmail = new JTextField();
        regPass = new JPasswordField();

        regBtn = new JButton("Submit");
        goLogin = new JButton("Back to Login");

        styleButton(regBtn);
        styleButton(goLogin);

        regBtn.addActionListener(this);
        goLogin.addActionListener(this);

        panel.add(title);
        panel.add(new JLabel("Username"));
        panel.add(regUser);
        panel.add(new JLabel("Email"));
        panel.add(regEmail);
        panel.add(new JLabel("Password"));
        panel.add(regPass);
        panel.add(regBtn);
        panel.add(goLogin);

        return panel;
    }

    // ================= STYLE =================
    void styleButton(JButton btn) {
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
    }

    // ================= ACTION =================
    @Override
    public void actionPerformed(ActionEvent e) {

        // 🔥 LOGIN
        if (e.getSource() == loginBtn) {

            try {
                String user = loginUser.getText();
                String pass = new String(loginPass.getPassword());

                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "All fields required");
                    return;
                }

                Connection con = JDBCConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(
                        "SELECT role FROM profile1 WHERE user=? AND password=?"
                );

                ps.setString(1, user);
                ps.setString(2, pass);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    String role = rs.getString("role");

                    JOptionPane.showMessageDialog(this, "Welcome " + user);

                    f.dispose();

                    if (role != null && role.equalsIgnoreCase("admin")) {
                        new service.AdminDashboard();
                    } else {
                        new service.QuizHome(user);
                    }

                } else {
                    result.setText("Invalid Credentials!");
                }

                con.close();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        // 🔥 REGISTER
        if (e.getSource() == regBtn) {

            try {
                String user = regUser.getText();
                String email = regEmail.getText();
                String pass = new String(regPass.getPassword());

                if (user.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "All fields required");
                    return;
                }

                Connection con = JDBCConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO profile1(user,email,password,role) VALUES (?,?,?,?)"
                );

                ps.setString(1, user);
                ps.setString(2, email);
                ps.setString(3, pass);
                ps.setString(4, "user");

                ps.executeUpdate();

                result.setText("Registered Successfully");

                cl.show(mainPanel, "login");

                con.close();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == goRegister)
            cl.show(mainPanel, "register");

        if (e.getSource() == goLogin)
            cl.show(mainPanel, "login");
    }
}