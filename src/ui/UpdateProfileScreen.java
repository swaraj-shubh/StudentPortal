package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import java.awt.*;

public class UpdateProfileScreen extends JFrame {

    private Student student;
    private JTextField txtName, txtBranch;
    private JPasswordField txtPassword;
    private JComboBox<Integer> cmbSemester;
    private StudentDAO dao = new StudentDAO();

    public UpdateProfileScreen(Student student) {
        this.student = student;

        setTitle("Update Profile");
        setSize(400, 360);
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
        JLabel title = new JLabel("Update Profile", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(30, 60, 114));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 5, 20, 5);
        panel.add(title, gbc);
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 5, 8, 5);

        // Name (pre-filled)
        addLabel(panel, gbc, "Name:", 1);
        txtName = new JTextField(student.getName());
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(txtName, gbc);

        // Password
        addLabel(panel, gbc, "New Password:", 2);
        txtPassword = new JPasswordField(student.getPassword());
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(txtPassword, gbc);

        // Branch
        addLabel(panel, gbc, "Branch:", 3);
        txtBranch = new JTextField(student.getBranch());
        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(txtBranch, gbc);

        // Semester
        addLabel(panel, gbc, "Semester:", 4);
        Integer[] semesters = {1, 2, 3, 4, 5, 6, 7, 8};
        cmbSemester = new JComboBox<>(semesters);
        cmbSemester.setSelectedItem(student.getSemester());
        gbc.gridx = 1; gbc.gridy = 4;
        panel.add(cmbSemester, gbc);

        // Save button
        JButton btnSave = new JButton("Save Changes");
        btnSave.setBackground(new Color(243, 156, 18));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Arial", Font.BOLD, 13));
        btnSave.setFocusPainted(false);
        btnSave.setBorderPainted(false);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        panel.add(btnSave, gbc);

        // Cancel button
        JButton btnCancel = new JButton("← Cancel");
        btnCancel.setBackground(new Color(127, 140, 141));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Arial", Font.BOLD, 13));
        btnCancel.setFocusPainted(false);
        btnCancel.setBorderPainted(false);
        gbc.gridy = 6;
        gbc.insets = new Insets(5, 5, 5, 5);
        panel.add(btnCancel, gbc);

        btnSave.addActionListener(e -> handleUpdate());
        btnCancel.addActionListener(e -> {
            new StudentDashboard(student).setVisible(true);
            dispose();
        });

        add(panel);
    }

    private void handleUpdate() {
        String name     = txtName.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String branch   = txtBranch.getText().trim();
        int semester    = (int) cmbSemester.getSelectedItem();

        if (name.isEmpty() || password.isEmpty() || branch.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Update local student object
        student.setName(name);
        student.setPassword(password);
        student.setBranch(branch);
        student.setSemester(semester);

        boolean success = dao.updateStudent(student);
        if (success) {
            JOptionPane.showMessageDialog(this, "✅ Profile updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            new StudentDashboard(student).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Update failed. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addLabel(JPanel panel, GridBagConstraints gbc, String text, int row) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        panel.add(lbl, gbc);
    }
}
