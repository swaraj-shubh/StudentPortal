package ui;

import model.Student;

import javax.swing.*;
import java.awt.*;

public class ProfileScreen extends JFrame {

    public ProfileScreen(Student s) {
        setTitle("My Profile");
        setSize(380, 360);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // just close this window, keep dashboard
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);

        // Title
        JLabel title = new JLabel("My Profile", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(30, 60, 114));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 5, 20, 5);
        panel.add(title, gbc);
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 5, 8, 5);

        // Profile info rows
        addRow(panel, gbc, "Student ID:",  String.valueOf(s.getId()),   1);
        addRow(panel, gbc, "Name:",        s.getName(),                 2);
        addRow(panel, gbc, "Email:",       s.getEmail(),                3);
        addRow(panel, gbc, "Branch:",      s.getBranch(),               4);
        addRow(panel, gbc, "Semester:",    String.valueOf(s.getSemester()), 5);

        // Close button
        JButton btnClose = new JButton("Close");
        btnClose.setBackground(new Color(52, 152, 219));
        btnClose.setForeground(Color.WHITE);
        btnClose.setFont(new Font("Arial", Font.BOLD, 13));
        btnClose.setFocusPainted(false);
        btnClose.setBorderPainted(false);
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 60, 5, 60);
        panel.add(btnClose, gbc);

        btnClose.addActionListener(e -> dispose());

        add(panel);
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, String label, String value, int row) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        lbl.setForeground(new Color(80, 80, 80));
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(lbl, gbc);

        JLabel val = new JLabel(value);
        val.setFont(new Font("Arial", Font.PLAIN, 13));
        val.setForeground(new Color(30, 60, 114));
        gbc.gridx = 1; gbc.gridy = row;
        panel.add(val, gbc);
    }
}
