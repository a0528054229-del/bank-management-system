package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
public class EmployeeProfileForm extends JFrame {

    JTextField idField;
    JTextField nameField;
    JTextField emailField;
    JTextField cityField;
    JTextField positionField;
    JTextField departmentField;
    JTextField salaryField;
    JTextField shiftField;

    JComboBox<String> statusBox;

    JButton refreshButton;
    JButton backButton;

    int currentEmployeeId;
    String currentEmployeeName = "";
    String currentPosition = "";
    String currentDepartment = "";
    double currentSalary = 0.0;
    String currentShift = "";

    public EmployeeProfileForm(int employeeId) {
        this(employeeId, "", "", "", 0.0, "");
    }

    public EmployeeProfileForm(int employeeId, String employeeName, String position, String department, double salary, String shift) {

        currentEmployeeId = employeeId;
        currentEmployeeName = employeeName;
        currentPosition = position;
        currentDepartment = department;
        currentSalary = salary;
        currentShift = shift;

        setTitle("Employee Profile");
        setSize(1450, 850);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 245, 255));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBounds(0, 0, 420, 850);
        leftPanel.setBackground(new Color(20, 45, 110));
        add(leftPanel);

        JLabel title1 = new JLabel("EMPLOYEE", SwingConstants.CENTER);
        title1.setBounds(20, 70, 360, 60);
        title1.setFont(new Font("Segoe UI", Font.BOLD, 48));
        title1.setForeground(Color.WHITE);
        leftPanel.add(title1);

        JLabel title2 = new JLabel("PROFILE", SwingConstants.CENTER);
        title2.setBounds(20, 135, 360, 60);
        title2.setFont(new Font("Segoe UI", Font.BOLD, 48));
        title2.setForeground(new Color(120, 180, 255));
        leftPanel.add(title2);

        JLabel iconLabel = new JLabel("👨‍💼");
        iconLabel.setBounds(120, 250, 180, 150);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 120));
        leftPanel.add(iconLabel);

        JLabel infoLabel = new JLabel(
                "<html><center>Employee information<br>connected directly<br>to database system.</center></html>",
                SwingConstants.CENTER
        );
        infoLabel.setBounds(50, 470, 300, 120);
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        infoLabel.setForeground(new Color(220, 230, 255));
        leftPanel.add(infoLabel);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBounds(460, 40, 930, 730);
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 220), 2));
        add(rightPanel);

        JLabel sectionTitle = new JLabel("Employee Information");
        sectionTitle.setBounds(40, 30, 450, 40);
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        sectionTitle.setForeground(new Color(20, 45, 110));
        rightPanel.add(sectionTitle);

        int labelX1 = 70;
        int fieldX1 = 280;
        int labelX2 = 500;
        int fieldX2 = 660;
        int y = 130;
        int gap = 80;

        addLabel(rightPanel, "Employee ID", labelX1, y);
        idField = addField(rightPanel, fieldX1, y);

        y += gap;
        addLabel(rightPanel, "Full Name", labelX1, y);
        nameField = addField(rightPanel, fieldX1, y);

        y += gap;
        addLabel(rightPanel, "Email", labelX1, y);
        emailField = addField(rightPanel, fieldX1, y);

        y += gap;
        addLabel(rightPanel, "City", labelX1, y);
        cityField = addField(rightPanel, fieldX1, y);

        int y2 = 130;

        addLabel(rightPanel, "Position", labelX2, y2);
        positionField = addField(rightPanel, fieldX2, y2);

        y2 += gap;
        addLabel(rightPanel, "Department", labelX2, y2);
        departmentField = addField(rightPanel, fieldX2, y2);

        y2 += gap;
        addLabel(rightPanel, "Salary", labelX2, y2);
        salaryField = addField(rightPanel, fieldX2, y2);

        y2 += gap;
        addLabel(rightPanel, "Work Shift", labelX2, y2);
        shiftField = addField(rightPanel, fieldX2, y2);

        JLabel statusLabel = new JLabel("Employee Status");
        statusLabel.setBounds(330, 500, 250, 35);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        statusLabel.setForeground(new Color(20, 45, 110));
        rightPanel.add(statusLabel);

        statusBox = new JComboBox<>(new String[]{"ACTIVE", "VACATION", "OFFLINE"});
        statusBox.setBounds(330, 550, 260, 45);
        statusBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        rightPanel.add(statusBox);

        refreshButton = createButton("REFRESH", 180, 650);
        rightPanel.add(refreshButton);

        backButton = createButton("BACK", 520, 650);
        rightPanel.add(backButton);

        loadEmployeeData();

        refreshButton.addActionListener(e -> loadEmployeeData());

        backButton.addActionListener(e -> {
            dispose();
            new EmployeeDashboard(employeeId).setVisible(true);
        });

        setVisible(true);
    }

    private void loadEmployeeData() {

        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "SELECT e.employee_id, p.first_name, p.last_name, p.email, p.city, " +
                            "e.position, e.department, e.salary, e.work_shift " +
                            "FROM employee e " +
                            "JOIN person p ON e.person_id = p.person_id " +
                            "WHERE e.employee_id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, currentEmployeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                currentEmployeeId = rs.getInt("employee_id");
                currentEmployeeName = rs.getString("first_name") + " " + rs.getString("last_name");
                currentPosition = rs.getString("position");
                currentDepartment = rs.getString("department");
                currentSalary = rs.getDouble("salary");
                currentShift = rs.getString("work_shift");

                idField.setText(String.valueOf(currentEmployeeId));
                nameField.setText(currentEmployeeName);
                emailField.setText(rs.getString("email"));
                cityField.setText(rs.getString("city"));
                positionField.setText(currentPosition);
                departmentField.setText(currentDepartment);
                salaryField.setText(String.valueOf(currentSalary));
                shiftField.setText(currentShift);

            } else {
                JOptionPane.showMessageDialog(this, "Employee not found");
            }

            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void addLabel(JPanel panel, String text, int x, int y) {

        JLabel label = new JLabel(text);
        label.setBounds(x, y, 180, 35);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(new Color(20, 45, 110));
        panel.add(label);
    }

    private JTextField addField(JPanel panel, int x, int y) {

        JTextField field = new JTextField();
        field.setBounds(x, y, 220, 42);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setEditable(false);
        field.setBorder(BorderFactory.createLineBorder(new Color(140, 160, 220), 2));
        panel.add(field);
        return field;
    }

    private JButton createButton(String text, int x, int y) {

        JButton button = new JButton(text);
        button.setBounds(x, y, 240, 55);
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setBackground(new Color(75, 120, 210));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(35, 70, 150), 3));
        return button;
    }
}