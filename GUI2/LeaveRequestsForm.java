package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class LeaveRequestsForm extends JFrame {

    JTextField leaveIdField;
    JTextField employeeIdField;
    JTextField leaveTypeField;
    JTextField startDateField;
    JTextField endDateField;
    JTextField totalDaysField;
    JTextField approvedByField;

    JTextArea reasonArea;

    JComboBox<String> statusBox;

    JTable table;
    DefaultTableModel model;

    int employeeId;
    String employeeName;
    String position;
    String department;
    double salary;
    String shift;

    public LeaveRequestsForm(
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

        setTitle("Leave Requests");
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

        JLabel title1 = new JLabel("LEAVE", SwingConstants.CENTER);
        title1.setBounds(25, 90, 360, 60);
        title1.setFont(new Font("Segoe UI", Font.BOLD, 50));
        title1.setForeground(Color.WHITE);
        leftPanel.add(title1);

        JLabel title2 = new JLabel("REQUESTS", SwingConstants.CENTER);
        title2.setBounds(25, 155, 360, 60);
        title2.setFont(new Font("Segoe UI", Font.BOLD, 50));
        title2.setForeground(new Color(120, 180, 255));
        leftPanel.add(title2);

        JLabel iconLabel = new JLabel("📄");
        iconLabel.setBounds(145, 285, 150, 120);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 105));
        leftPanel.add(iconLabel);

        JLabel desc = new JLabel(
                "<html><center>Manage your leave requests only,<br>approvals, and vacation tracking.</center></html>",
                SwingConstants.CENTER
        );
        desc.setBounds(45, 490, 330, 90);
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        desc.setForeground(new Color(220, 230, 255));
        leftPanel.add(desc);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBounds(450, 35, 980, 730);
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 220), 2));
        add(rightPanel);

        JLabel sectionTitle = new JLabel("Employee Leave Information");
        sectionTitle.setBounds(40, 25, 600, 40);
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        sectionTitle.setForeground(new Color(25, 50, 120));
        rightPanel.add(sectionTitle);

        addLabel(rightPanel, "Leave ID", 50, 90);
        leaveIdField = addField(rightPanel, 240, 90);

        addLabel(rightPanel, "Employee ID", 520, 90);
        employeeIdField = addField(rightPanel, 690, 90);
        employeeIdField.setText(String.valueOf(employeeId));
        employeeIdField.setEditable(false);

        addLabel(rightPanel, "Leave Type", 50, 150);
        leaveTypeField = addField(rightPanel, 240, 150);

        addLabel(rightPanel, "Start Date", 520, 150);
        startDateField = addField(rightPanel, 690, 150);

        addLabel(rightPanel, "End Date", 50, 210);
        endDateField = addField(rightPanel, 240, 210);

        addLabel(rightPanel, "Total Days", 520, 210);
        totalDaysField = addField(rightPanel, 690, 210);

        addLabel(rightPanel, "Status", 50, 270);
        statusBox = new JComboBox<>(new String[]{"pending", "approved", "rejected"});
        statusBox.setBounds(240, 270, 220, 42);
        statusBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        rightPanel.add(statusBox);

        addLabel(rightPanel, "Approved By", 520, 270);
        approvedByField = addField(rightPanel, 690, 270);

        JLabel reasonLabel = new JLabel("Reason");
        reasonLabel.setBounds(50, 335, 180, 35);
        reasonLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        reasonLabel.setForeground(new Color(25, 50, 120));
        rightPanel.add(reasonLabel);

        reasonArea = new JTextArea();
        reasonArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JScrollPane reasonScroll = new JScrollPane(reasonArea);
        reasonScroll.setBounds(50, 375, 860, 85);
        rightPanel.add(reasonScroll);

        JButton addButton = createButton("ADD", 50, 485);
        JButton updateButton = createButton("UPDATE", 240, 485);
        JButton deleteButton = createButton("DELETE", 430, 485);
        JButton searchButton = createButton("SEARCH", 620, 485);
        JButton viewButton = createButton("VIEW MY LEAVES", 50, 555);
        viewButton.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JButton clearButton = createButton("CLEAR", 240, 555);
        JButton backButton = createButton("BACK", 430, 555);

        rightPanel.add(addButton);
        rightPanel.add(updateButton);
        rightPanel.add(deleteButton);
        rightPanel.add(searchButton);
        rightPanel.add(viewButton);
        rightPanel.add(clearButton);
        rightPanel.add(backButton);

        model = new DefaultTableModel() {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addColumn("Leave ID");
        model.addColumn("Employee ID");
        model.addColumn("Leave Type");
        model.addColumn("Start Date");
        model.addColumn("End Date");
        model.addColumn("Total Days");
        model.addColumn("Reason");
        model.addColumn("Status");
        model.addColumn("Approved By");

        table = new JTable(model);
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBounds(40, 620, 900, 90);
        rightPanel.add(tableScroll);

        addButton.addActionListener(e -> addLeave());
        updateButton.addActionListener(e -> updateLeave());
        deleteButton.addActionListener(e -> deleteLeave());
        searchButton.addActionListener(e -> searchLeave());
        viewButton.addActionListener(e -> loadTable());
        clearButton.addActionListener(e -> clearFields());

        backButton.addActionListener(e -> {
            dispose();
            new EmployeeDashboard(employeeId).setVisible(true);
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int row = table.getSelectedRow();

                if (row >= 0) {
                    leaveIdField.setText(model.getValueAt(row, 0).toString());
                    employeeIdField.setText(model.getValueAt(row, 1).toString());
                    leaveTypeField.setText(model.getValueAt(row, 2).toString());
                    startDateField.setText(model.getValueAt(row, 3).toString());
                    endDateField.setText(model.getValueAt(row, 4).toString());
                    totalDaysField.setText(model.getValueAt(row, 5).toString());
                    reasonArea.setText(model.getValueAt(row, 6).toString());
                    statusBox.setSelectedItem(model.getValueAt(row, 7).toString());
                    approvedByField.setText(model.getValueAt(row, 8).toString());
                }
            }
        });

        loadTable();

        setVisible(true);
    }

    private void addLeave() {

        try {

            if (
                    leaveIdField.getText().trim().isEmpty()
                            ||
                            leaveTypeField.getText().trim().isEmpty()
                            ||
                            startDateField.getText().trim().isEmpty()
                            ||
                            endDateField.getText().trim().isEmpty()
                            ||
                            totalDaysField.getText().trim().isEmpty()
                            ||
                            reasonArea.getText().trim().isEmpty()
                            ||
                            approvedByField.getText().trim().isEmpty()
            ) {

                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "INSERT INTO employeeleaverequests " +
                            "(leave_id, employee_id, leave_type, start_date, end_date, total_days, reason, approval_status, approved_by) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(leaveIdField.getText().trim()));
            ps.setInt(2, employeeId);
            ps.setString(3, leaveTypeField.getText().trim());
            ps.setDate(4, Date.valueOf(startDateField.getText().trim()));
            ps.setDate(5, Date.valueOf(endDateField.getText().trim()));
            ps.setInt(6, Integer.parseInt(totalDaysField.getText().trim()));
            ps.setString(7, reasonArea.getText().trim());
            ps.setString(8, statusBox.getSelectedItem().toString());
            ps.setInt(9, Integer.parseInt(approvedByField.getText().trim()));

            ps.executeUpdate();

            conn.close();

            JOptionPane.showMessageDialog(this, "Leave Request Added Successfully");

            loadTable();
            clearFields();

        } catch (SQLIntegrityConstraintViolationException e) {

            JOptionPane.showMessageDialog(this, "Leave ID already exists or Approved By ID is invalid.");

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid date format.\nDate must be: YYYY-MM-DD"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void updateLeave() {

        try {

            if (leaveIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Leave ID.");
                return;
            }

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "UPDATE employeeleaverequests SET " +
                            "leave_type=?, start_date=?, end_date=?, total_days=?, reason=?, approval_status=?, approved_by=? " +
                            "WHERE leave_id=? AND employee_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, leaveTypeField.getText().trim());
            ps.setDate(2, Date.valueOf(startDateField.getText().trim()));
            ps.setDate(3, Date.valueOf(endDateField.getText().trim()));
            ps.setInt(4, Integer.parseInt(totalDaysField.getText().trim()));
            ps.setString(5, reasonArea.getText().trim());
            ps.setString(6, statusBox.getSelectedItem().toString());
            ps.setInt(7, Integer.parseInt(approvedByField.getText().trim()));
            ps.setInt(8, Integer.parseInt(leaveIdField.getText().trim()));
            ps.setInt(9, employeeId);

            int rows = ps.executeUpdate();

            conn.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Leave Request Updated Successfully");
                loadTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Leave request not found for your employee ID.");
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid date format.\nDate must be: YYYY-MM-DD"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void deleteLeave() {

        try {

            if (leaveIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Leave ID.");
                return;
            }

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "DELETE FROM employeeleaverequests " +
                            "WHERE leave_id=? AND employee_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(leaveIdField.getText().trim()));
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            conn.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Leave Request Deleted Successfully");
                loadTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Leave request not found for your employee ID.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void searchLeave() {

        try {

            if (leaveIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Leave ID to search.");
                return;
            }

            model.setRowCount(0);

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM employeeleaverequests " +
                            "WHERE leave_id=? AND employee_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(leaveIdField.getText().trim()));
            ps.setInt(2, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                leaveIdField.setText(String.valueOf(rs.getInt("leave_id")));
                employeeIdField.setText(String.valueOf(rs.getInt("employee_id")));
                leaveTypeField.setText(rs.getString("leave_type"));
                startDateField.setText(rs.getDate("start_date").toString());
                endDateField.setText(rs.getDate("end_date").toString());
                totalDaysField.setText(String.valueOf(rs.getInt("total_days")));
                reasonArea.setText(rs.getString("reason"));
                statusBox.setSelectedItem(rs.getString("approval_status"));
                approvedByField.setText(String.valueOf(rs.getInt("approved_by")));

                model.addRow(new Object[]{
                        rs.getInt("leave_id"),
                        rs.getInt("employee_id"),
                        rs.getString("leave_type"),
                        rs.getDate("start_date"),
                        rs.getDate("end_date"),
                        rs.getInt("total_days"),
                        rs.getString("reason"),
                        rs.getString("approval_status"),
                        rs.getInt("approved_by")
                });

            } else {

                JOptionPane.showMessageDialog(this, "No leave request found for your employee ID.");
            }

            conn.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void loadTable() {

        model.setRowCount(0);

        try {

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM employeeleaverequests " +
                            "WHERE employee_id=? " +
                            "ORDER BY leave_id";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("leave_id"),
                        rs.getInt("employee_id"),
                        rs.getString("leave_type"),
                        rs.getDate("start_date"),
                        rs.getDate("end_date"),
                        rs.getInt("total_days"),
                        rs.getString("reason"),
                        rs.getString("approval_status"),
                        rs.getInt("approved_by")
                });
            }

            conn.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void clearFields() {

        leaveIdField.setText("");
        employeeIdField.setText(String.valueOf(employeeId));
        leaveTypeField.setText("");
        startDateField.setText("");
        endDateField.setText("");
        totalDaysField.setText("");
        reasonArea.setText("");
        statusBox.setSelectedIndex(0);
        approvedByField.setText("");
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