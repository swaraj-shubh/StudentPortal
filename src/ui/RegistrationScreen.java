package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import java.awt.*;

public class RegistrationScreen extends JFrame {

    private JTextField txtName, txtEmail, txtBranch;
    private JPasswordField txtPassword;
    private JComboBox<Integer> cmbSemester;
    private StudentDAO dao = new StudentDAO();

    public RegistrationScreen() {
        setTitle("Student Registration");
        setSize(420, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 5, 6, 5);

        // Title
        JLabel title = new JLabel("Create Account", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(30, 60, 114));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 5, 20, 5);
        panel.add(title, gbc);
        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 5, 6, 5);

        // Fields
        txtName     = addField(panel, gbc, "Full Name:",     1);
        txtEmail    = addField(panel, gbc, "Email:",         2);
        txtPassword = new JPasswordField();
        addLabelAndField(panel, gbc, "Password:", txtPassword, 3);
        txtBranch   = addField(panel, gbc, "Branch:",        4);

        // Semester dropdown
        JLabel lblSem = new JLabel("Semester:");
        lblSem.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(lblSem, gbc);

        Integer[] semesters = {1, 2, 3, 4, 5, 6, 7, 8};
        cmbSemester = new JComboBox<>(semesters);
        gbc.gridx = 1; gbc.gridy = 5;
        panel.add(cmbSemester, gbc);

        // Register button
        JButton btnRegister = new JButton("Register");
        styleButton(btnRegister, new Color(46, 204, 113));
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        panel.add(btnRegister, gbc);

        // Back button
        JButton btnBack = new JButton("← Back to Welcome");
        styleButton(btnBack, new Color(127, 140, 141));
        gbc.gridy = 7;
        gbc.insets = new Insets(5, 5, 5, 5);
        panel.add(btnBack, gbc);

        // Actions
        btnRegister.addActionListener(e -> handleRegister());
        btnBack.addActionListener(e -> {
            new WelcomeScreen().setVisible(true);
            dispose();
        });

        add(panel);
    }

    private void handleRegister() {
        String name     = txtName.getText().trim();
        String email    = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String branch   = txtBranch.getText().trim();
        int semester    = (int) cmbSemester.getSelectedItem();

        // Validate
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || branch.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Enter a valid email address!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (dao.emailExists(email)) {
            JOptionPane.showMessageDialog(this, "Email already registered!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Student s = new Student(name, email, password, branch, semester);
        boolean success = dao.registerStudent(s);

        if (success) {
            JOptionPane.showMessageDialog(this, "✅ Registration successful! Please login.", "Success", JOptionPane.INFORMATION_MESSAGE);
            new StudentLoginScreen().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Helper: add a text field with label
    private JTextField addField(JPanel panel, GridBagConstraints gbc, String labelText, int row) {
        JTextField field = new JTextField();
        addLabelAndField(panel, gbc, labelText, field, row);
        return field;
    }

    private void addLabelAndField(JPanel panel, GridBagConstraints gbc, String labelText, JComponent field, int row) {
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(lbl, gbc);
        gbc.gridx = 1; gbc.gridy = row;
        panel.add(field, gbc);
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
