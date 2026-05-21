package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import java.awt.*;

public class StudentLoginScreen extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private StudentDAO dao = new StudentDAO();

    public StudentLoginScreen() {
        setTitle("Student Login");
        setSize(380, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);

        // Title
        JLabel title = new JLabel("Student Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(30, 60, 114));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 5, 20, 5);
        panel.add(title, gbc);
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 5, 8, 5);

        // Email
        panel.add(makeLabel("Email:"), at(gbc, 0, 1));
        txtEmail = new JTextField();
        panel.add(txtEmail, at(gbc, 1, 1));

        // Password
        panel.add(makeLabel("Password:"), at(gbc, 0, 2));
        txtPassword = new JPasswordField();
        panel.add(txtPassword, at(gbc, 1, 2));

        // Login button
        JButton btnLogin = new JButton("Login");
        styleButton(btnLogin, new Color(52, 152, 219));
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        panel.add(btnLogin, gbc);

        // Back button
        JButton btnBack = new JButton("← Back");
        styleButton(btnBack, new Color(127, 140, 141));
        gbc.gridy = 4;
        gbc.insets = new Insets(5, 5, 5, 5);
        panel.add(btnBack, gbc);

        // Actions
        btnLogin.addActionListener(e -> handleLogin());
        btnBack.addActionListener(e -> {
            new WelcomeScreen().setVisible(true);
            dispose();
        });

        add(panel);
    }

    private void handleLogin() {
        String email    = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email and password.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Student student = dao.loginStudent(email, password);
        if (student != null) {
            JOptionPane.showMessageDialog(this, "Welcome, " + student.getName() + "! 👋", "Login Successful", JOptionPane.INFORMATION_MESSAGE);
            new StudentDashboard(student).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid email or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", Font.PLAIN, 13));
        return lbl;
    }

    private GridBagConstraints at(GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x; gbc.gridy = y; gbc.gridwidth = 1;
        return gbc;
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(200, 36));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
