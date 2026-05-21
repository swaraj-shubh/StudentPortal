package ui;

import javax.swing.*;
import java.awt.*;

public class AdminLoginScreen extends JFrame {

    // Hardcoded admin credentials (simple approach for college project)
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "admin123";

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public AdminLoginScreen() {
        setTitle("Admin Login");
        setSize(360, 280);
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
        JLabel title = new JLabel("🔐 Admin Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(231, 76, 60));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 5, 20, 5);
        panel.add(title, gbc);
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 5, 8, 5);

        // Username
        JLabel lblUser = new JLabel("Username:");
        lblUser.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(lblUser, gbc);
        txtUsername = new JTextField();
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(txtUsername, gbc);

        // Password
        JLabel lblPass = new JLabel("Password:");
        lblPass.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(lblPass, gbc);
        txtPassword = new JPasswordField();
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(txtPassword, gbc);

        // Login button
        JButton btnLogin = new JButton("Login as Admin");
        btnLogin.setBackground(new Color(231, 76, 60));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 13));
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        panel.add(btnLogin, gbc);

        // Back button
        JButton btnBack = new JButton("← Back");
        btnBack.setBackground(new Color(127, 140, 141));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 13));
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        gbc.gridy = 4;
        gbc.insets = new Insets(5, 5, 5, 5);
        panel.add(btnBack, gbc);

        btnLogin.addActionListener(e -> handleAdminLogin());
        btnBack.addActionListener(e -> {
            new WelcomeScreen().setVisible(true);
            dispose();
        });

        add(panel);
    }

    private void handleAdminLogin() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        if (user.equals(ADMIN_USER) && pass.equals(ADMIN_PASS)) {
            JOptionPane.showMessageDialog(this, "Welcome, Admin! 🎉", "Login Successful", JOptionPane.INFORMATION_MESSAGE);
            new AdminDashboard().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid admin credentials.", "Access Denied", JOptionPane.ERROR_MESSAGE);
        }
    }
}
