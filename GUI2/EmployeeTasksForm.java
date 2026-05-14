package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class EmployeeTasksForm extends JFrame {

    JTextField taskIdField;
    JTextField employeeIdField;
    JTextField employeeNameField;
    JTextField taskTitleField;
    JTextField dueDateField;

    JComboBox<String> priorityBox;
    JComboBox<String> statusBox;

    JTextArea descriptionArea;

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

    public EmployeeTasksForm(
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

        setTitle("Employee Tasks");
        setSize(1500, 850);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(235, 240, 252));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBounds(0, 0, 380, 850);
        leftPanel.setBackground(new Color(20, 45, 110));
        add(leftPanel);

        JLabel title1 = new JLabel("EMPLOYEE", SwingConstants.CENTER);
        title1.setBounds(20, 90, 330, 60);
        title1.setFont(new Font("Segoe UI", Font.BOLD, 42));
        title1.setForeground(Color.WHITE);
        leftPanel.add(title1);

        JLabel title2 = new JLabel("TASKS", SwingConstants.CENTER);
        title2.setBounds(20, 150, 330, 60);
        title2.setFont(new Font("Segoe UI", Font.BOLD, 42));
        title2.setForeground(new Color(120, 180, 255));
        leftPanel.add(title2);

        JLabel icon = new JLabel("📋", SwingConstants.CENTER);
        icon.setBounds(100, 260, 170, 120);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 95));
        leftPanel.add(icon);

        JLabel desc = new JLabel(
                "<html><center>Manage and view your tasks only,<br>based on your employee ID.</center></html>",
                SwingConstants.CENTER
        );
        desc.setBounds(40, 500, 300, 100);
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        desc.setForeground(new Color(220, 230, 255));
        leftPanel.add(desc);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBounds(420, 35, 1020, 740);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 220), 2));
        add(mainPanel);

        JLabel sectionTitle = new JLabel("Task Information");
        sectionTitle.setBounds(40, 25, 400, 40);
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        sectionTitle.setForeground(new Color(20, 45, 110));
        mainPanel.add(sectionTitle);

        int labelX1 = 50;
        int fieldX1 = 250;
        int labelX2 = 540;
        int fieldX2 = 720;
        int y = 90;
        int gap = 65;

        addLabel(mainPanel, "Task ID", labelX1, y);
        taskIdField = addField(mainPanel, fieldX1, y);

        addLabel(mainPanel, "Employee ID", labelX2, y);
        employeeIdField = addField(mainPanel, fieldX2, y);
        employeeIdField.setText(String.valueOf(employeeId));
        employeeIdField.setEditable(false);

        y += gap;

        addLabel(mainPanel, "Task Title", labelX1, y);
        taskTitleField = addField(mainPanel, fieldX1, y);

        addLabel(mainPanel, "Employee Name", labelX2, y);
        employeeNameField = addField(mainPanel, fieldX2, y);
        employeeNameField.setText(employeeName);
        employeeNameField.setEditable(false);

        y += gap;

        addLabel(mainPanel, "Due Date", labelX1, y);
        dueDateField = addField(mainPanel, fieldX1, y);

        addLabel(mainPanel, "Priority", labelX2, y);
        priorityBox = new JComboBox<>(new String[]{"high", "medium", "low"});
        priorityBox.setBounds(fieldX2, y, 220, 42);
        priorityBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        mainPanel.add(priorityBox);

        y += gap;

        addLabel(mainPanel, "Status", labelX1, y);
        statusBox = new JComboBox<>(new String[]{"pending", "in progress", "completed"});
        statusBox.setBounds(fieldX1, y, 220, 42);
        statusBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        mainPanel.add(statusBox);

        JLabel descLabel = new JLabel("Task Description");
        descLabel.setBounds(50, 340, 300, 35);
        descLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        descLabel.setForeground(new Color(20, 45, 110));
        mainPanel.add(descLabel);

        descriptionArea = new JTextArea();
        descriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JScrollPane descScroll = new JScrollPane(descriptionArea);
        descScroll.setBounds(50, 380, 890, 75);
        mainPanel.add(descScroll);

        addButton = createButton("ADD", 50, 475);
        updateButton = createButton("UPDATE", 240, 475);
        deleteButton = createButton("DELETE", 430, 475);
        searchButton = createButton("SEARCH", 620, 475);
        viewAllButton = createButton("VIEW ALL", 810, 475);

        clearButton = createButton("CLEAR", 240, 540);
        backButton = createButton("BACK", 530, 540);

        mainPanel.add(addButton);
        mainPanel.add(updateButton);
        mainPanel.add(deleteButton);
        mainPanel.add(searchButton);
        mainPanel.add(viewAllButton);
        mainPanel.add(clearButton);
        mainPanel.add(backButton);

        model = new DefaultTableModel() {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addColumn("Task ID");
        model.addColumn("Employee ID");
        model.addColumn("Title");
        model.addColumn("Description");
        model.addColumn("Assigned Date");
        model.addColumn("Due Date");
        model.addColumn("Priority");
        model.addColumn("Status");
        model.addColumn("Assigned By");

        table = new JTable(model);
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBounds(50, 610, 890, 95);
        mainPanel.add(tableScroll);

        addButton.addActionListener(e -> addTask());
        updateButton.addActionListener(e -> updateTask());
        deleteButton.addActionListener(e -> deleteTask());
        searchButton.addActionListener(e -> searchTask());
        viewAllButton.addActionListener(e -> loadMyTasks());
        clearButton.addActionListener(e -> clearFields());

        backButton.addActionListener(e -> {
            dispose();
            new EmployeeDashboard(employeeId).setVisible(true);
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int row = table.getSelectedRow();

                if (row >= 0) {
                    taskIdField.setText(model.getValueAt(row, 0).toString());
                    employeeIdField.setText(model.getValueAt(row, 1).toString());
                    taskTitleField.setText(model.getValueAt(row, 2).toString());
                    descriptionArea.setText(model.getValueAt(row, 3).toString());
                    dueDateField.setText(model.getValueAt(row, 5).toString());
                    priorityBox.setSelectedItem(model.getValueAt(row, 6).toString());
                    statusBox.setSelectedItem(model.getValueAt(row, 7).toString());
                }
            }
        });

        loadMyTasks();

        setVisible(true);
    }

    private void addTask() {

        try {

            if (
                    taskIdField.getText().trim().isEmpty()
                            ||
                            taskTitleField.getText().trim().isEmpty()
                            ||
                            dueDateField.getText().trim().isEmpty()
                            ||
                            descriptionArea.getText().trim().isEmpty()
            ) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields.");
                return;
            }

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "INSERT INTO employeetasks " +
                            "(task_id, employee_id, task_title, task_description, assigned_date, due_date, priority_level, task_status, assigned_by) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(taskIdField.getText().trim()));
            ps.setInt(2, employeeId);
            ps.setString(3, taskTitleField.getText().trim());
            ps.setString(4, descriptionArea.getText().trim());
            ps.setDate(5, Date.valueOf(java.time.LocalDate.now()));
            ps.setDate(6, Date.valueOf(dueDateField.getText().trim()));
            ps.setString(7, priorityBox.getSelectedItem().toString());
            ps.setString(8, statusBox.getSelectedItem().toString());
            ps.setInt(9, employeeId);

            ps.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Task Added Successfully!");

            loadMyTasks();
            clearFields();

        } catch (SQLIntegrityConstraintViolationException e) {

            JOptionPane.showMessageDialog(this, "Task ID already exists or assigned_by is invalid.");

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this, "Invalid date format. Use YYYY-MM-DD.");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void updateTask() {

        try {

            if (taskIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Task ID.");
                return;
            }

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "UPDATE employeetasks SET " +
                            "task_title=?, task_description=?, due_date=?, priority_level=?, task_status=? " +
                            "WHERE task_id=? AND employee_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, taskTitleField.getText().trim());
            ps.setString(2, descriptionArea.getText().trim());
            ps.setDate(3, Date.valueOf(dueDateField.getText().trim()));
            ps.setString(4, priorityBox.getSelectedItem().toString());
            ps.setString(5, statusBox.getSelectedItem().toString());
            ps.setInt(6, Integer.parseInt(taskIdField.getText().trim()));
            ps.setInt(7, employeeId);

            int rows = ps.executeUpdate();
            conn.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Task Updated Successfully!");
                loadMyTasks();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Task not found for your employee ID.");
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this, "Invalid date format. Use YYYY-MM-DD.");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void deleteTask() {

        try {

            if (taskIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Task ID.");
                return;
            }

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "DELETE FROM employeetasks " +
                            "WHERE task_id=? AND employee_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(taskIdField.getText().trim()));
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();
            conn.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Task Deleted Successfully!");
                loadMyTasks();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Task not found for your employee ID.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void searchTask() {

        try {

            if (taskIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Task ID to search.");
                return;
            }

            model.setRowCount(0);

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM employeetasks " +
                            "WHERE task_id=? AND employee_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(taskIdField.getText().trim()));
            ps.setInt(2, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                taskIdField.setText(String.valueOf(rs.getInt("task_id")));
                employeeIdField.setText(String.valueOf(rs.getInt("employee_id")));
                taskTitleField.setText(rs.getString("task_title"));
                descriptionArea.setText(rs.getString("task_description"));
                dueDateField.setText(rs.getDate("due_date").toString());
                priorityBox.setSelectedItem(rs.getString("priority_level"));
                statusBox.setSelectedItem(rs.getString("task_status"));

                model.addRow(new Object[]{
                        rs.getInt("task_id"),
                        rs.getInt("employee_id"),
                        rs.getString("task_title"),
                        rs.getString("task_description"),
                        rs.getDate("assigned_date"),
                        rs.getDate("due_date"),
                        rs.getString("priority_level"),
                        rs.getString("task_status"),
                        rs.getInt("assigned_by")
                });

            } else {

                JOptionPane.showMessageDialog(this, "Task not found for your employee ID.");
            }

            conn.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadMyTasks() {

        model.setRowCount(0);

        try {

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM employeetasks " +
                            "WHERE employee_id=? " +
                            "ORDER BY task_id";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("task_id"),
                        rs.getInt("employee_id"),
                        rs.getString("task_title"),
                        rs.getString("task_description"),
                        rs.getDate("assigned_date"),
                        rs.getDate("due_date"),
                        rs.getString("priority_level"),
                        rs.getString("task_status"),
                        rs.getInt("assigned_by")
                });
            }

            conn.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void clearFields() {

        taskIdField.setText("");
        taskTitleField.setText("");
        dueDateField.setText("");
        descriptionArea.setText("");
        priorityBox.setSelectedIndex(0);
        statusBox.setSelectedIndex(0);

        employeeIdField.setText(String.valueOf(employeeId));
        employeeNameField.setText(employeeName);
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