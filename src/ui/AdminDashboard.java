package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminDashboard extends JFrame {

    private StudentDAO dao = new StudentDAO();
    private JTable table;
    private DefaultTableModel tableModel;

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(700, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ── Title Bar ────────────────────────────────────────────────
        JLabel title = new JLabel("Admin Dashboard - All Students", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(30, 60, 114));
        panel.add(title, BorderLayout.NORTH);

        // ── Table ────────────────────────────────────────────────────
        String[] columns = {"ID", "Name", "Email", "Branch", "Semester"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false; // read-only table
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(30, 60, 114));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(52, 152, 219, 80));

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // ── Bottom Button Panel ──────────────────────────────────────
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setBackground(Color.WHITE);

        JButton btnRefresh = makeButton("🔄  Refresh", new Color(52, 152, 219));
        JButton btnDelete  = makeButton("🗑️  Delete Selected", new Color(231, 76, 60));
        JButton btnLogout  = makeButton("🚪  Logout", new Color(127, 140, 141));

        btnPanel.add(btnRefresh);
        btnPanel.add(btnDelete);
        btnPanel.add(btnLogout);
        panel.add(btnPanel, BorderLayout.SOUTH);

        // ── Actions ──────────────────────────────────────────────────
        btnRefresh.addActionListener(e -> loadStudents());
        btnDelete.addActionListener(e -> deleteSelectedStudent());
        btnLogout.addActionListener(e -> {
            new WelcomeScreen().setVisible(true);
            dispose();
        });

        add(panel);

        // Load data on open
        loadStudents();
    }

    private void loadStudents() {
        tableModel.setRowCount(0); // clear table

        List<Student> students = dao.getAllStudents();
        for (Student s : students) {
            tableModel.addRow(new Object[]{
                s.getId(),
                s.getName(),
                s.getEmail(),
                s.getBranch(),
                s.getSemester()
            });
        }

        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students found in the database.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void deleteSelectedStudent() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int studentId   = (int) tableModel.getValueAt(selectedRow, 0);
        String studentName = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Delete student \"" + studentName + "\" (ID: " + studentId + ")?\nThis cannot be undone.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = dao.deleteStudent(studentId);
            if (success) {
                JOptionPane.showMessageDialog(this, "✅ Student deleted successfully.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
                loadStudents(); // refresh table
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete student.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private JButton makeButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(180, 38));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
