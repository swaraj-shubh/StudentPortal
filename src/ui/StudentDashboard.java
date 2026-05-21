package ui;

import model.Student;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {

    private Student student;

    public StudentDashboard(Student student) {
        this.student = student;

        setTitle("Student Dashboard - " + student.getName());
        setSize(400, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 60, 114));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 40, 10, 40);
        gbc.gridx = 0;

        // Welcome label
        JLabel lblWelcome = new JLabel("Hello, " + student.getName() + " 👋", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 18));
        lblWelcome.setForeground(Color.WHITE);
        gbc.gridy = 0;
        gbc.insets = new Insets(25, 20, 5, 20);
        panel.add(lblWelcome, gbc);

        JLabel lblSub = new JLabel("What would you like to do?", SwingConstants.CENTER);
        lblSub.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSub.setForeground(new Color(180, 200, 255));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 20, 20, 20);
        panel.add(lblSub, gbc);

        gbc.insets = new Insets(8, 40, 8, 40);

        // Buttons
        JButton btnView = createButton("📋  View Profile", new Color(52, 152, 219));
        gbc.gridy = 2;
        panel.add(btnView, gbc);

        JButton btnUpdate = createButton("✏️  Update Profile", new Color(243, 156, 18));
        gbc.gridy = 3;
        panel.add(btnUpdate, gbc);

        JButton btnLogout = createButton("🚪  Logout", new Color(231, 76, 60));
        gbc.gridy = 4;
        panel.add(btnLogout, gbc);

        // Actions
        btnView.addActionListener(e -> new ProfileScreen(student).setVisible(true));

        btnUpdate.addActionListener(e -> {
            new UpdateProfileScreen(student).setVisible(true);
            dispose();
        });

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Logout?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new WelcomeScreen().setVisible(true);
                dispose();
            }
        });

        add(panel);
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(220, 42));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
