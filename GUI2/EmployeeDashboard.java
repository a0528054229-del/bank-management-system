package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDashboard extends JFrame {

    int employeeId;

    String employeeName = "";
    String position = "";
    String department = "";
    String shift = "";

    double salary = 0.0;

    JLabel nameLabel;
    JLabel positionLabel;
    JLabel departmentLabel;
    JLabel salaryLabel;
    JLabel shiftLabel;

    JButton profileButton;
    JButton attendanceButton;
    JButton tasksButton;
    JButton leaveButton;
    JButton logoutButton;

    public EmployeeDashboard(int employeeId) {

        this.employeeId = employeeId;

        loadEmployeeData();

        setTitle("Employee Dashboard");
        setSize(1500, 900);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(235, 242, 255));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBounds(0, 0, 390, 900);
        leftPanel.setBackground(new Color(18, 40, 95));
        add(leftPanel);

        ImageIcon employeeIcon = new ImageIcon("src/images/logo.png");
        Image employeeImage = employeeIcon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
        employeeIcon = new ImageIcon(employeeImage);

        JLabel employeeImageLabel = new JLabel(employeeIcon);
        employeeImageLabel.setBounds(105, 45, 180, 180);
        leftPanel.add(employeeImageLabel);

        nameLabel = new JLabel(employeeName, SwingConstants.CENTER);
        nameLabel.setBounds(25, 245, 340, 40);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 27));
        nameLabel.setForeground(Color.WHITE);
        leftPanel.add(nameLabel);

        JLabel employeeText = new JLabel("EMPLOYEE PANEL", SwingConstants.CENTER);
        employeeText.setBounds(30, 285, 330, 35);
        employeeText.setFont(new Font("Segoe UI", Font.PLAIN, 19));
        employeeText.setForeground(new Color(180, 210, 255));
        leftPanel.add(employeeText);

        profileButton = createSideButton("👤", "PROFILE", 250);
        attendanceButton = createSideButton("🕘", "ATTENDANCE", 345);
        tasksButton = createSideButton("📋", "TASKS", 440);
        leaveButton = createSideButton("📄", "LEAVE REQUESTS", 535);


        leftPanel.add(profileButton);
        leftPanel.add(attendanceButton);
        leftPanel.add(tasksButton);
        leftPanel.add(leaveButton);


        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBounds(430, 40, 1000, 760);
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 220), 3));
        add(rightPanel);

        JLabel titleLabel = new JLabel("EMPLOYEE DASHBOARD", SwingConstants.CENTER);
        titleLabel.setBounds(210, 35, 580, 50);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 40));
        titleLabel.setForeground(new Color(18, 40, 95));
        rightPanel.add(titleLabel);

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(null);
        infoPanel.setBounds(60, 120, 880, 230);
        infoPanel.setBackground(new Color(240, 245, 255));
        infoPanel.setBorder(BorderFactory.createLineBorder(new Color(120, 150, 220), 3));
        rightPanel.add(infoPanel);

        positionLabel = createInfoLabel("POSITION : " + position, 40, 45);
        infoPanel.add(positionLabel);

        departmentLabel = createInfoLabel("DEPARTMENT : " + department, 460, 45);
        infoPanel.add(departmentLabel);

        salaryLabel = createInfoLabel("SALARY : " + salary + " $", 40, 135);
        infoPanel.add(salaryLabel);

        shiftLabel = createInfoLabel("SHIFT : " + shift, 460, 135);
        infoPanel.add(shiftLabel);

        JPanel feedbackPanel = new JPanel();
        feedbackPanel.setLayout(null);
        feedbackPanel.setBounds(60, 390, 880, 220);
        feedbackPanel.setBackground(new Color(18, 45, 105));
        feedbackPanel.setBorder(BorderFactory.createLineBorder(new Color(120, 170, 255), 3));
        rightPanel.add(feedbackPanel);

        JLabel feedbackTitle = new JLabel("EMPLOYEE FEEDBACK", SwingConstants.CENTER);
        feedbackTitle.setBounds(240, 20, 400, 40);
        feedbackTitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        feedbackTitle.setForeground(Color.WHITE);
        feedbackPanel.add(feedbackTitle);

        JTextArea feedbackArea = new JTextArea();

        feedbackArea.setText(
                "BS BANK Employee Review\n\n" +
                        "✔ Attendance status: Excellent\n" +
                        "✔ Task completion rate: High\n" +
                        "✔ Customer satisfaction: Positive\n" +
                        "✔ Performance level: Outstanding"
        );
        feedbackArea.setEditable(false);
        feedbackArea.setBackground(new Color(18, 45, 105));
        feedbackArea.setForeground(Color.WHITE);
        feedbackArea.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        feedbackArea.setBounds(270, 75, 420, 120);
        feedbackPanel.add(feedbackArea);

        logoutButton = createLogoutButton("↪   LOGOUT");
        rightPanel.add(logoutButton);

        profileButton.addActionListener(e -> {
            dispose();
            new EmployeeProfileForm(employeeId).setVisible(true);
        });

        attendanceButton.addActionListener(e -> {
            dispose();
            new EmployeeAttendanceForm(
                    employeeId,
                    employeeName,
                    position,
                    department,
                    salary,
                    shift
            ).setVisible(true);
        });

        tasksButton.addActionListener(e -> {
            dispose();
            new EmployeeTasksForm(
                    employeeId,
                    employeeName,
                    position,
                    department,
                    salary,
                    shift
            ).setVisible(true);
        });

        leaveButton.addActionListener(e -> {
            dispose();
            new LeaveRequestsForm(
                    employeeId,
                    employeeName,
                    position,
                    department,
                    salary,
                    shift
            ).setVisible(true);
        });



        logoutButton.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

        setVisible(true);
    }

    private void loadEmployeeData() {

        try {

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM employee WHERE employee_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                position = rs.getString("position");
                department = rs.getString("department");
                shift = rs.getString("work_shift");
                salary = rs.getDouble("salary");

                int personId = rs.getInt("person_id");

                String sql2 =
                        "SELECT first_name, last_name FROM person WHERE person_id=?";

                PreparedStatement ps2 = conn.prepareStatement(sql2);
                ps2.setInt(1, personId);

                ResultSet rs2 = ps2.executeQuery();

                if (rs2.next()) {

                    employeeName =
                            rs2.getString("first_name")
                                    + " "
                                    + rs2.getString("last_name");
                }

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Employee not found"
                );
            }

            conn.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    ex.getMessage()
            );
        }
    }

    private JLabel createInfoLabel(String text, int x, int y) {

        JLabel label = new JLabel(text);

        label.setBounds(x, y, 400, 40);
        label.setFont(new Font("Segoe UI", Font.BOLD, 23));
        label.setForeground(new Color(18, 40, 95));

        return label;
    }

    private JButton createSideButton(String icon, String text, int y) {

        JButton button = new JButton(icon + "   " + text);

        button.setBounds(35, y, 320, 72);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Segoe UI Emoji", Font.BOLD, 20));
        button.setBackground(new Color(70, 115, 185));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(
                BorderFactory.createLineBorder(
                        new Color(20, 50, 100),
                        3
                )
        );

        return button;
    }

    private JButton createLogoutButton(String text) {

        JButton button = new JButton(text);

        button.setBounds(360, 650, 280, 65);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setFont(new Font("Segoe UI Emoji", Font.BOLD, 22));
        button.setBackground(new Color(200, 60, 60));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(
                BorderFactory.createLineBorder(
                        new Color(120, 20, 20),
                        3
                )
        );

        return button;
    }
}