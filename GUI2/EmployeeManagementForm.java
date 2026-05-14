package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class EmployeeManagementForm extends JFrame {

    JTextField personIdField, firstNameField, lastNameField, emailField, usernameField, passwordField;
    JTextField cityField, streetField, buildingField;
    JTextField employeeIdField, hireDateField, shiftField, positionField, departmentField, salaryField;

    JButton addButton, updateButton, deleteButton, searchButton, viewButton, clearButton, backButton;

    JTable table;
    DefaultTableModel model;

    public EmployeeManagementForm() {

        setTitle("Employee Management");
        setSize(1200, 750);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(225, 238, 250));

        JLabel title = new JLabel("Employee Management");
        title.setBounds(400, 20, 500, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(new Color(25, 65, 120));
        add(title);

        int x1 = 60;
        int x2 = 210;
        int y = 90;
        int gap = 38;

        addLabel("Person ID", x1, y);
        personIdField = addTextField(x2, y);

        y += gap;
        addLabel("First Name", x1, y);
        firstNameField = addTextField(x2, y);

        y += gap;
        addLabel("Last Name", x1, y);
        lastNameField = addTextField(x2, y);

        y += gap;
        addLabel("Email", x1, y);
        emailField = addTextField(x2, y);

        y += gap;
        addLabel("Username", x1, y);
        usernameField = addTextField(x2, y);

        y += gap;
        addLabel("Password", x1, y);
        passwordField = addTextField(x2, y);

        y += gap;
        addLabel("City", x1, y);
        cityField = addTextField(x2, y);

        y += gap;
        addLabel("Street", x1, y);
        streetField = addTextField(x2, y);

        y += gap;
        addLabel("Building No.", x1, y);
        buildingField = addTextField(x2, y);

        int x3 = 470;
        int x4 = 640;
        y = 90;

        addLabel("Employee ID", x3, y);
        employeeIdField = addTextField(x4, y);

        y += gap;
        addLabel("Hire Date", x3, y);
        hireDateField = addTextField(x4, y);

        y += gap;
        addLabel("Work Shift", x3, y);
        shiftField = addTextField(x4, y);

        y += gap;
        addLabel("Position", x3, y);
        positionField = addTextField(x4, y);

        y += gap;
        addLabel("Department", x3, y);
        departmentField = addTextField(x4, y);

        y += gap;
        addLabel("Salary", x3, y);
        salaryField = addTextField(x4, y);

        addButton = addButton("Add", 880, 90);
        updateButton = addButton("Update", 880, 145);
        deleteButton = addButton("Delete", 880, 200);
        searchButton = addButton("Search", 880, 255);
        viewButton = addButton("View All", 880, 310);
        clearButton = addButton("Clear", 880, 365);
        backButton = addButton("Back", 880, 420);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Employee ID");
        model.addColumn("Person ID");
        model.addColumn("Name");
        model.addColumn("Email");
        model.addColumn("Shift");
        model.addColumn("Position");
        model.addColumn("Department");
        model.addColumn("Salary");
        model.addColumn("Hire Date");

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 500, 1080, 180);
        add(scrollPane);

        addButton.addActionListener(e -> addEmployee());
        updateButton.addActionListener(e -> updateEmployee());
        deleteButton.addActionListener(e -> deleteEmployee());
        searchButton.addActionListener(e -> searchEmployee());
        viewButton.addActionListener(e -> viewEmployees());
        clearButton.addActionListener(e -> clearFields());

        backButton.addActionListener(e -> {
            dispose();
            new ManagerDashboard().setVisible(true);
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();

                employeeIdField.setText(model.getValueAt(row, 0).toString());
                personIdField.setText(model.getValueAt(row, 1).toString());

                String fullName = model.getValueAt(row, 2).toString();
                String[] parts = fullName.split(" ", 2);

                firstNameField.setText(parts[0]);

                if (parts.length > 1) {
                    lastNameField.setText(parts[1]);
                } else {
                    lastNameField.setText("");
                }

                emailField.setText(model.getValueAt(row, 3).toString());
                shiftField.setText(model.getValueAt(row, 4).toString());
                positionField.setText(model.getValueAt(row, 5).toString());
                departmentField.setText(model.getValueAt(row, 6).toString());
                salaryField.setText(model.getValueAt(row, 7).toString());
                hireDateField.setText(model.getValueAt(row, 8).toString());
            }
        });

        viewEmployees();
    }

    private void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 150, 30);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(new Color(25, 65, 120));
        add(label);
    }

    private JTextField addTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 220, 30);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(field);
        return field;
    }

    private JButton addButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 180, 40);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(new Color(120, 170, 220));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        add(button);
        return button;
    }

    private void addEmployee() {
        try {
            Connection conn = DatabaseConnection.connect();

            String checkPersonSql = "SELECT * FROM Person WHERE person_id = ?";
            PreparedStatement checkPersonPs = conn.prepareStatement(checkPersonSql);
            checkPersonPs.setInt(1, Integer.parseInt(personIdField.getText()));
            ResultSet personRs = checkPersonPs.executeQuery();

            if (personRs.next()) {
                JOptionPane.showMessageDialog(this, "Person ID already exists");
                conn.close();
                return;
            }

            String checkEmployeeSql = "SELECT * FROM Employee WHERE employee_id = ?";
            PreparedStatement checkEmployeePs = conn.prepareStatement(checkEmployeeSql);
            checkEmployeePs.setInt(1, Integer.parseInt(employeeIdField.getText()));
            ResultSet employeeRs = checkEmployeePs.executeQuery();

            if (employeeRs.next()) {
                JOptionPane.showMessageDialog(this, "Employee ID already exists");
                conn.close();
                return;
            }

            String personSql = "INSERT INTO Person (person_id, first_name, last_name, email, role, username, password, city, street, building_number) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement personPs = conn.prepareStatement(personSql);

            personPs.setInt(1, Integer.parseInt(personIdField.getText()));
            personPs.setString(2, firstNameField.getText());
            personPs.setString(3, lastNameField.getText());
            personPs.setString(4, emailField.getText());
            personPs.setString(5, "employee");
            personPs.setString(6, usernameField.getText());
            personPs.setString(7, passwordField.getText());
            personPs.setString(8, cityField.getText());
            personPs.setString(9, streetField.getText());
            personPs.setString(10, buildingField.getText());

            personPs.executeUpdate();

            String employeeSql = "INSERT INTO Employee (employee_id, hire_date, work_shift, position, department, salary, person_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement employeePs = conn.prepareStatement(employeeSql);

            employeePs.setInt(1, Integer.parseInt(employeeIdField.getText()));
            employeePs.setDate(2, Date.valueOf(hireDateField.getText()));
            employeePs.setString(3, shiftField.getText());
            employeePs.setString(4, positionField.getText());
            employeePs.setString(5, departmentField.getText());
            employeePs.setDouble(6, Double.parseDouble(salaryField.getText()));
            employeePs.setInt(7, Integer.parseInt(personIdField.getText()));

            employeePs.executeUpdate();

            conn.close();

            JOptionPane.showMessageDialog(this, "Employee added successfully");
            viewEmployees();
            clearFields();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateEmployee() {
        try {
            Connection conn = DatabaseConnection.connect();

            String personSql = "UPDATE Person SET first_name=?, last_name=?, email=?, username=?, password=?, city=?, street=?, building_number=? WHERE person_id=?";
            PreparedStatement personPs = conn.prepareStatement(personSql);

            personPs.setString(1, firstNameField.getText());
            personPs.setString(2, lastNameField.getText());
            personPs.setString(3, emailField.getText());
            personPs.setString(4, usernameField.getText());
            personPs.setString(5, passwordField.getText());
            personPs.setString(6, cityField.getText());
            personPs.setString(7, streetField.getText());
            personPs.setString(8, buildingField.getText());
            personPs.setInt(9, Integer.parseInt(personIdField.getText()));

            int personRows = personPs.executeUpdate();

            String employeeSql = "UPDATE Employee SET hire_date=?, work_shift=?, position=?, department=?, salary=? WHERE employee_id=?";
            PreparedStatement employeePs = conn.prepareStatement(employeeSql);

            employeePs.setDate(1, Date.valueOf(hireDateField.getText()));
            employeePs.setString(2, shiftField.getText());
            employeePs.setString(3, positionField.getText());
            employeePs.setString(4, departmentField.getText());
            employeePs.setDouble(5, Double.parseDouble(salaryField.getText()));
            employeePs.setInt(6, Integer.parseInt(employeeIdField.getText()));

            int employeeRows = employeePs.executeUpdate();

            conn.close();

            if (personRows > 0 && employeeRows > 0) {
                JOptionPane.showMessageDialog(this, "Employee updated successfully");
                viewEmployees();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Employee not found");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteEmployee() {
        try {
            Connection conn = DatabaseConnection.connect();

            String employeeSql = "DELETE FROM Employee WHERE employee_id=?";
            PreparedStatement employeePs = conn.prepareStatement(employeeSql);
            employeePs.setInt(1, Integer.parseInt(employeeIdField.getText()));
            int employeeRows = employeePs.executeUpdate();

            String personSql = "DELETE FROM Person WHERE person_id=?";
            PreparedStatement personPs = conn.prepareStatement(personSql);
            personPs.setInt(1, Integer.parseInt(personIdField.getText()));
            int personRows = personPs.executeUpdate();

            conn.close();

            if (employeeRows > 0 && personRows > 0) {
                JOptionPane.showMessageDialog(this, "Employee deleted successfully");
                viewEmployees();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Employee not found");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void searchEmployee() {
        model.setRowCount(0);

        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT e.employee_id, e.person_id, p.first_name, p.last_name, p.email, e.work_shift, e.position, e.department, e.salary, e.hire_date " +
                    "FROM Employee e JOIN Person p ON e.person_id = p.person_id WHERE e.employee_id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(employeeIdField.getText()));

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("employee_id"),
                        rs.getInt("person_id"),
                        rs.getString("first_name") + " " + rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("work_shift"),
                        rs.getString("position"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getDate("hire_date")
                });
            }

            conn.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void viewEmployees() {
        model.setRowCount(0);

        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT e.employee_id, e.person_id, p.first_name, p.last_name, p.email, e.work_shift, e.position, e.department, e.salary, e.hire_date " +
                    "FROM Employee e JOIN Person p ON e.person_id = p.person_id";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("employee_id"),
                        rs.getInt("person_id"),
                        rs.getString("first_name") + " " + rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("work_shift"),
                        rs.getString("position"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getDate("hire_date")
                });
            }

            conn.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void clearFields() {
        personIdField.setText("");
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
        usernameField.setText("");
        passwordField.setText("");
        cityField.setText("");
        streetField.setText("");
        buildingField.setText("");
        employeeIdField.setText("");
        hireDateField.setText("");
        shiftField.setText("");
        positionField.setText("");
        departmentField.setText("");
        salaryField.setText("");
    }
}