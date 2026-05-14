package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class EmployeeAttendanceForm extends JFrame {

    JTextField attendanceIdField;
    JTextField employeeIdField;
    JTextField employeeNameField;
    JTextField positionField;
    JTextField attendanceDateField;
    JTextField checkInField;
    JTextField checkOutField;
    JTextField workHoursField;
    JTextField notesField;

    JComboBox<String> statusBox;

    JTable table;
    DefaultTableModel model;

    JButton addButton;
    JButton updateButton;
    JButton deleteButton;
    JButton searchButton;
    JButton viewAllButton;
    JButton clearButton;
    JButton backButton;

    int employeeId;
    String employeeName;
    String position;
    String department;
    double salary;
    String shift;

    public EmployeeAttendanceForm(
            int employeeId,
            String employeeName,
            String position,
            String department,
            double salary,
            String shift
    ) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.position = position;
        this.department = department;
        this.salary = salary;
        this.shift = shift;

        setTitle("Employee Attendance");
        setSize(1500, 850);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 245, 255));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBounds(0, 0, 420, 850);
        leftPanel.setBackground(new Color(25, 50, 120));
        add(leftPanel);

        JLabel title1 = new JLabel("EMPLOYEE", SwingConstants.CENTER);
        title1.setBounds(20, 80, 370, 60);
        title1.setFont(new Font("Segoe UI", Font.BOLD, 48));
        title1.setForeground(Color.WHITE);
        leftPanel.add(title1);

        JLabel title2 = new JLabel("ATTENDANCE", SwingConstants.CENTER);
        title2.setBounds(20, 145, 370, 60);
        title2.setFont(new Font("Segoe UI", Font.BOLD, 48));
        title2.setForeground(new Color(120, 180, 255));
        leftPanel.add(title2);

        JLabel iconLabel = new JLabel("🕒");
        iconLabel.setBounds(140, 270, 150, 120);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 100));
        leftPanel.add(iconLabel);

        JLabel desc = new JLabel(
                "<html><center>Track your attendance only,<br>check-in times and work status.</center></html>",
                SwingConstants.CENTER
        );
        desc.setBounds(50, 470, 320, 80);
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        desc.setForeground(new Color(220, 230, 255));
        leftPanel.add(desc);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBounds(450, 30, 980, 500);
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 220), 2));
        add(rightPanel);

        JLabel sectionTitle = new JLabel("Attendance Information");
        sectionTitle.setBounds(40, 25, 500, 40);
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        sectionTitle.setForeground(new Color(25, 50, 120));
        rightPanel.add(sectionTitle);

        int labelX1 = 50;
        int fieldX1 = 240;
        int labelX2 = 520;
        int fieldX2 = 690;
        int y = 90;
        int gap = 55;

        addLabel(rightPanel, "Attendance ID", labelX1, y);
        attendanceIdField = addField(rightPanel, fieldX1, y);

        addLabel(rightPanel, "Employee ID", labelX2, y);
        employeeIdField = addField(rightPanel, fieldX2, y);
        employeeIdField.setText(String.valueOf(employeeId));
        employeeIdField.setEditable(false);

        y += gap;

        addLabel(rightPanel, "Attendance Date", labelX1, y);
        attendanceDateField = addField(rightPanel, fieldX1, y);

        addLabel(rightPanel, "Employee Name", labelX2, y);
        employeeNameField = addField(rightPanel, fieldX2, y);
        employeeNameField.setText(employeeName);
        employeeNameField.setEditable(false);

        y += gap;

        addLabel(rightPanel, "Check In", labelX1, y);
        checkInField = addField(rightPanel, fieldX1, y);

        addLabel(rightPanel, "Position", labelX2, y);
        positionField = addField(rightPanel, fieldX2, y);
        positionField.setText(position);
        positionField.setEditable(false);

        y += gap;

        addLabel(rightPanel, "Check Out", labelX1, y);
        checkOutField = addField(rightPanel, fieldX1, y);

        addLabel(rightPanel, "Work Hours", labelX2, y);
        workHoursField = addField(rightPanel, fieldX2, y);

        y += gap;

        addLabel(rightPanel, "Status", labelX1, y);
        statusBox = new JComboBox<>(new String[]{"present", "absent", "late"});
        statusBox.setBounds(fieldX1, y, 220, 42);
        statusBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        rightPanel.add(statusBox);

        addLabel(rightPanel, "Notes", labelX2, y);
        notesField = addField(rightPanel, fieldX2, y);

        addButton = createButton("ADD", 50, 380);
        rightPanel.add(addButton);

        updateButton = createButton("UPDATE", 240, 380);
        rightPanel.add(updateButton);

        deleteButton = createButton("DELETE", 430, 380);
        rightPanel.add(deleteButton);

        searchButton = createButton("SEARCH", 620, 380);
        rightPanel.add(searchButton);

        viewAllButton = createButton("VIEW MY RECORDS", 810, 380);
        viewAllButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        rightPanel.add(viewAllButton);

        clearButton = createButton("CLEAR", 240, 440);
        rightPanel.add(clearButton);

        backButton = createButton("BACK", 525, 440);
        rightPanel.add(backButton);

        model = new DefaultTableModel() {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addColumn("Attendance ID");
        model.addColumn("Employee ID");
        model.addColumn("Date");
        model.addColumn("Check In");
        model.addColumn("Check Out");
        model.addColumn("Work Hours");
        model.addColumn("Status");
        model.addColumn("Notes");

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBounds(450, 560, 980, 210);
        add(tableScroll);

        addButton.addActionListener(e -> addAttendance());
        updateButton.addActionListener(e -> updateAttendance());
        deleteButton.addActionListener(e -> deleteAttendance());
        searchButton.addActionListener(e -> searchAttendance());
        viewAllButton.addActionListener(e -> loadTable());
        clearButton.addActionListener(e -> clearFields());

        backButton.addActionListener(e -> {
            dispose();
            new EmployeeDashboard(employeeId).setVisible(true);
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int row = table.getSelectedRow();

                if (row >= 0) {
                    attendanceIdField.setText(model.getValueAt(row, 0).toString());
                    employeeIdField.setText(model.getValueAt(row, 1).toString());
                    attendanceDateField.setText(model.getValueAt(row, 2).toString());
                    checkInField.setText(model.getValueAt(row, 3).toString());
                    checkOutField.setText(model.getValueAt(row, 4).toString());
                    workHoursField.setText(model.getValueAt(row, 5).toString());
                    statusBox.setSelectedItem(model.getValueAt(row, 6).toString());
                    notesField.setText(model.getValueAt(row, 7).toString());
                }
            }
        });

        loadTable();

        setVisible(true);
    }

    private void addAttendance() {

        try {

            if (
                    attendanceIdField.getText().trim().isEmpty()
                            ||
                            attendanceDateField.getText().trim().isEmpty()
                            ||
                            checkInField.getText().trim().isEmpty()
                            ||
                            checkOutField.getText().trim().isEmpty()
                            ||
                            workHoursField.getText().trim().isEmpty()
            ) {

                JOptionPane.showMessageDialog(this, "Please fill all required fields.");
                return;
            }

            Connection con = DatabaseConnection.connect();

            String sql =
                    "INSERT INTO employeeattendance " +
                            "(attendance_id, employee_id, attendance_date, check_in, check_out, work_hours, attendance_status, notes) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(attendanceIdField.getText().trim()));
            ps.setInt(2, employeeId);
            ps.setDate(3, Date.valueOf(attendanceDateField.getText().trim()));
            ps.setTime(4, Time.valueOf(checkInField.getText().trim()));
            ps.setTime(5, Time.valueOf(checkOutField.getText().trim()));
            ps.setDouble(6, Double.parseDouble(workHoursField.getText().trim()));
            ps.setString(7, statusBox.getSelectedItem().toString());
            ps.setString(8, notesField.getText().trim());

            ps.executeUpdate();

            con.close();

            JOptionPane.showMessageDialog(this, "Attendance Added Successfully");

            loadTable();
            clearFields();

        } catch (SQLIntegrityConstraintViolationException e) {

            JOptionPane.showMessageDialog(this, "Attendance ID already exists.");

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid date or time format.\nDate must be: YYYY-MM-DD\nTime must be: HH:MM:SS"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void updateAttendance() {

        try {

            if (attendanceIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Attendance ID.");
                return;
            }

            Connection con = DatabaseConnection.connect();

            String sql =
                    "UPDATE employeeattendance SET " +
                            "attendance_date=?, check_in=?, check_out=?, work_hours=?, attendance_status=?, notes=? " +
                            "WHERE attendance_id=? AND employee_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDate(1, Date.valueOf(attendanceDateField.getText().trim()));
            ps.setTime(2, Time.valueOf(checkInField.getText().trim()));
            ps.setTime(3, Time.valueOf(checkOutField.getText().trim()));
            ps.setDouble(4, Double.parseDouble(workHoursField.getText().trim()));
            ps.setString(5, statusBox.getSelectedItem().toString());
            ps.setString(6, notesField.getText().trim());
            ps.setInt(7, Integer.parseInt(attendanceIdField.getText().trim()));
            ps.setInt(8, employeeId);

            int rows = ps.executeUpdate();

            con.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Attendance Updated Successfully");
                loadTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Attendance not found for your employee ID.");
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid date or time format.\nDate must be: YYYY-MM-DD\nTime must be: HH:MM:SS"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void deleteAttendance() {

        try {

            if (attendanceIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Attendance ID.");
                return;
            }

            Connection con = DatabaseConnection.connect();

            String sql =
                    "DELETE FROM employeeattendance " +
                            "WHERE attendance_id=? AND employee_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(attendanceIdField.getText().trim()));
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            con.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Attendance Deleted Successfully");
                loadTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Attendance not found for your employee ID.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void searchAttendance() {

        try {

            if (attendanceIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Attendance ID to search.");
                return;
            }

            model.setRowCount(0);

            Connection con = DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM employeeattendance " +
                            "WHERE attendance_id=? AND employee_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(attendanceIdField.getText().trim()));
            ps.setInt(2, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                attendanceIdField.setText(String.valueOf(rs.getInt("attendance_id")));
                employeeIdField.setText(String.valueOf(rs.getInt("employee_id")));
                attendanceDateField.setText(rs.getDate("attendance_date").toString());
                checkInField.setText(rs.getTime("check_in").toString());
                checkOutField.setText(rs.getTime("check_out").toString());
                workHoursField.setText(String.valueOf(rs.getDouble("work_hours")));
                statusBox.setSelectedItem(rs.getString("attendance_status"));
                notesField.setText(rs.getString("notes"));

                model.addRow(new Object[]{
                        rs.getInt("attendance_id"),
                        rs.getInt("employee_id"),
                        rs.getDate("attendance_date"),
                        rs.getTime("check_in"),
                        rs.getTime("check_out"),
                        rs.getDouble("work_hours"),
                        rs.getString("attendance_status"),
                        rs.getString("notes")
                });

            } else {

                JOptionPane.showMessageDialog(this, "No attendance found for your employee ID.");
            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadTable() {

        model.setRowCount(0);

        try {

            Connection con = DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM employeeattendance " +
                            "WHERE employee_id=? " +
                            "ORDER BY attendance_id";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("attendance_id"),
                        rs.getInt("employee_id"),
                        rs.getDate("attendance_date"),
                        rs.getTime("check_in"),
                        rs.getTime("check_out"),
                        rs.getDouble("work_hours"),
                        rs.getString("attendance_status"),
                        rs.getString("notes")
                });
            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void clearFields() {

        attendanceIdField.setText("");
        attendanceDateField.setText("");
        checkInField.setText("");
        checkOutField.setText("");
        workHoursField.setText("");
        notesField.setText("");
        statusBox.setSelectedIndex(0);

        employeeIdField.setText(String.valueOf(employeeId));
        employeeNameField.setText(employeeName);
        positionField.setText(position);
    }

    private void addLabel(JPanel panel, String text, int x, int y) {

        JLabel label = new JLabel(text);

        label.setBounds(x, y, 180, 35);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(new Color(25, 50, 120));

        panel.add(label);
    }

    private JTextField addField(JPanel panel, int x, int y) {

        JTextField field = new JTextField();

        field.setBounds(x, y, 220, 42);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setBorder(
                BorderFactory.createLineBorder(
                        new Color(140, 160, 220),
                        2
                )
        );

        panel.add(field);

        return field;
    }

    private JButton createButton(String text, int x, int y) {

        JButton button = new JButton(text);

        button.setBounds(x, y, 170, 50);
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setBackground(new Color(75, 120, 210));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(
                BorderFactory.createLineBorder(
                        new Color(35, 70, 150),
                        3
                )
        );

        return button;
    }
}