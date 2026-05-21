package ui;

import javax.swing.*;
import java.awt.*;

public class WelcomeScreen extends JFrame {

    public WelcomeScreen() {
        setTitle("Student Registration Portal");
        setSize(450, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center on screen
        setResizable(false);

        // ── Main Panel ──────────────────────────────────────────────
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(30, 60, 114));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        // ── Title ────────────────────────────────────────────────────
        JLabel title = new JLabel("🎓 Student Portal", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        gbc.gridy = 0;
        gbc.insets = new Insets(30, 20, 5, 20);
        panel.add(title, gbc);

        JLabel subtitle = new JLabel("College Registration System", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(180, 200, 255));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 20, 25, 20);
        panel.add(subtitle, gbc);

        // ── Buttons ──────────────────────────────────────────────────
        gbc.insets = new Insets(8, 40, 8, 40);

        JButton btnStudentLogin = createButton("Student Login", new Color(52, 152, 219));
        gbc.gridy = 2;
        panel.add(btnStudentLogin, gbc);

        JButton btnRegister = createButton("Student Registration", new Color(46, 204, 113));
        gbc.gridy = 3;
        panel.add(btnRegister, gbc);

        JButton btnAdminLogin = createButton("Admin Login", new Color(231, 76, 60));
        gbc.gridy = 4;
        panel.add(btnAdminLogin, gbc);

        JButton btnExit = createButton("Exit", new Color(127, 140, 141));
        gbc.gridy = 5;
        panel.add(btnExit, gbc);

        // ── Button Actions ───────────────────────────────────────────
        btnStudentLogin.addActionListener(e -> {
            new StudentLoginScreen().setVisible(true);
            dispose();
        });

        btnRegister.addActionListener(e -> {
            new RegistrationScreen().setVisible(true);
            dispose();
        });

        btnAdminLogin.addActionListener(e -> {
            new AdminLoginScreen().setVisible(true);
            dispose();
        });

        btnExit.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Exit the application?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        add(panel);
    }

    // ── Helper: styled button ────────────────────────────────────────
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(250, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new WelcomeScreen().setVisible(true));
    }
}
