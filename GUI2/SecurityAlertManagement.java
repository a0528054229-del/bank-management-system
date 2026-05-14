package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class SecurityAlertManagement extends JFrame {

    JTextField alertIdField, alertDateField, alertTimeField;
    JTextField severityField, descriptionField, personIdField, accountIdField;
    JComboBox<String> alertTypeBox, statusBox, severityBox;

    JTable table;
    DefaultTableModel model;

    public SecurityAlertManagement() {

        setTitle("Security Alert Management");
        setSize(1350, 780);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(225, 238, 250));

        JLabel title = new JLabel("Security Alert Management");
        title.setBounds(430, 25, 600, 50);
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(new Color(20, 60, 130));
        add(title);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 15);

        addLabel("Alert ID", 70, 120, labelFont);
        alertIdField = addTextField(230, 120, fieldFont);

        addLabel("Alert Type", 70, 175, labelFont);
        alertTypeBox = new JComboBox<>(new String[]{"Suspicious Login", "Fraudulent Activity", "Other"});
        alertTypeBox.setBounds(230, 175, 300, 35);
        add(alertTypeBox);

        addLabel("Alert Date", 70, 230, labelFont);
        alertDateField = addTextField(230, 230, fieldFont);

        addLabel("Alert Time", 70, 285, labelFont);
        alertTimeField = addTextField(230, 285, fieldFont);

        addLabel("Severity", 620, 120, labelFont);
        severityBox = new JComboBox<>(new String[]{"Low", "Medium", "High"});
        severityBox.setBounds(780, 120, 300, 35);
        add(severityBox);

        addLabel("Status", 620, 175, labelFont);
        statusBox = new JComboBox<>(new String[]{"Open", "Closed", "In Progress"});
        statusBox.setBounds(780, 175, 300, 35);
        add(statusBox);

        addLabel("Description", 620, 230, labelFont);
        descriptionField = addTextField(780, 230, fieldFont);

        addLabel("Person ID", 620, 285, labelFont);
        personIdField = addTextField(780, 285, fieldFont);

        addLabel("Account ID", 620, 340, labelFont);
        accountIdField = addTextField(780, 340, fieldFont);

        JButton addButton = createButton("Add");
        addButton.setBounds(1130, 115, 160, 45);
        add(addButton);

        JButton updateButton = createButton("Update");
        updateButton.setBounds(1130, 175, 160, 45);
        add(updateButton);

        JButton deleteButton = createButton("Delete");
        deleteButton.setBounds(1130, 235, 160, 45);
        add(deleteButton);

        JButton searchButton = createButton("Search");
        searchButton.setBounds(1130, 295, 160, 45);
        add(searchButton);

        JButton viewButton = createButton("View All");
        viewButton.setBounds(1130, 355, 160, 45);
        add(viewButton);

        JButton clearButton = createButton("Clear");
        clearButton.setBounds(1130, 415, 160, 45);
        add(clearButton);

        JButton backButton = createButton("Back");
        backButton.setBounds(1130, 475, 160, 45);
        add(backButton);

        model = new DefaultTableModel() {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addColumn("Alert ID");
        model.addColumn("Type");
        model.addColumn("Date");
        model.addColumn("Time");
        model.addColumn("Severity");
        model.addColumn("Status");
        model.addColumn("Description");
        model.addColumn("Person ID");
        model.addColumn("Account ID");

        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(40, 560, 1260, 150);
        add(pane);

        addButton.addActionListener(e -> addAlert());
        updateButton.addActionListener(e -> updateAlert());
        deleteButton.addActionListener(e -> deleteAlert());
        searchButton.addActionListener(e -> searchAlert());
        viewButton.addActionListener(e -> viewAllAlerts());
        clearButton.addActionListener(e -> clearFields());

        backButton.addActionListener(e -> {
            dispose();
            new ManagerDashboard().setVisible(true);
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int row = table.getSelectedRow();

                alertIdField.setText(model.getValueAt(row, 0).toString());
                alertTypeBox.setSelectedItem(model.getValueAt(row, 1).toString());
                alertDateField.setText(model.getValueAt(row, 2).toString());
                alertTimeField.setText(model.getValueAt(row, 3).toString());
                severityBox.setSelectedItem(model.getValueAt(row, 4).toString());
                statusBox.setSelectedItem(model.getValueAt(row, 5).toString());
                descriptionField.setText(model.getValueAt(row, 6).toString());
                personIdField.setText(model.getValueAt(row, 7).toString());
                accountIdField.setText(model.getValueAt(row, 8).toString());
            }
        });

        viewAllAlerts();
    }

    private void addLabel(String text, int x, int y, Font font) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 140, 30);
        label.setFont(font);
        label.setForeground(new Color(20, 60, 130));
        add(label);
    }

    private JTextField addTextField(int x, int y, Font font) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 300, 35);
        field.setFont(font);
        add(field);
        return field;
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(114, 162, 214));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btn.setFocusPainted(false);
        return btn;
    }

    private void addAlert() {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "INSERT INTO SecurityAlert (alert_id, alert_type, alert_date, alert_time, severity, status, description, person_id, account_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(alertIdField.getText()));
            ps.setString(2, alertTypeBox.getSelectedItem().toString());
            ps.setDate(3, Date.valueOf(alertDateField.getText()));
            ps.setTime(4, Time.valueOf(alertTimeField.getText()));
            ps.setString(5, severityBox.getSelectedItem().toString());
            ps.setString(6, statusBox.getSelectedItem().toString());
            ps.setString(7, descriptionField.getText());
            ps.setInt(8, Integer.parseInt(personIdField.getText()));
            ps.setInt(9, Integer.parseInt(accountIdField.getText()));

            ps.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Alert Added Successfully");

            viewAllAlerts();
            clearFields();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateAlert() {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "UPDATE SecurityAlert SET alert_type=?, alert_date=?, alert_time=?, severity=?, status=?, description=?, person_id=?, account_id=? WHERE alert_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, alertTypeBox.getSelectedItem().toString());
            ps.setDate(2, Date.valueOf(alertDateField.getText()));
            ps.setTime(3, Time.valueOf(alertTimeField.getText()));
            ps.setString(4, severityBox.getSelectedItem().toString());
            ps.setString(5, statusBox.getSelectedItem().toString());
            ps.setString(6, descriptionField.getText());
            ps.setInt(7, Integer.parseInt(personIdField.getText()));
            ps.setInt(8, Integer.parseInt(accountIdField.getText()));
            ps.setInt(9, Integer.parseInt(alertIdField.getText()));

            int rows = ps.executeUpdate();
            conn.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Alert Updated Successfully");
                viewAllAlerts();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Alert Not Found");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteAlert() {
        try {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this alert?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            Connection conn = DatabaseConnection.connect();

            String sql = "DELETE FROM SecurityAlert WHERE alert_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(alertIdField.getText()));

            int rows = ps.executeUpdate();
            conn.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Alert Deleted Successfully");
                viewAllAlerts();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Alert Not Found");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void searchAlert() {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT * FROM SecurityAlert WHERE alert_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(alertIdField.getText()));

            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            if (rs.next()) {
                alertIdField.setText(String.valueOf(rs.getInt("alert_id")));
                alertTypeBox.setSelectedItem(rs.getString("alert_type"));
                alertDateField.setText(rs.getDate("alert_date").toString());
                alertTimeField.setText(rs.getTime("alert_time").toString());
                severityBox.setSelectedItem(rs.getString("severity"));
                statusBox.setSelectedItem(rs.getString("status"));
                descriptionField.setText(rs.getString("description"));
                personIdField.setText(String.valueOf(rs.getInt("person_id")));
                accountIdField.setText(String.valueOf(rs.getInt("account_id")));

                model.addRow(new Object[] {
                        rs.getInt("alert_id"),
                        rs.getString("alert_type"),
                        rs.getDate("alert_date"),
                        rs.getTime("alert_time"),
                        rs.getString("severity"),
                        rs.getString("status"),
                        rs.getString("description"),
                        rs.getInt("person_id"),
                        rs.getInt("account_id")
                });
            } else {
                JOptionPane.showMessageDialog(this, "Alert Not Found");
            }

            conn.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void viewAllAlerts() {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT * FROM SecurityAlert ORDER BY alert_id";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[] {
                        rs.getInt("alert_id"),
                        rs.getString("alert_type"),
                        rs.getDate("alert_date"),
                        rs.getTime("alert_time"),
                        rs.getString("severity"),
                        rs.getString("status"),
                        rs.getString("description"),
                        rs.getInt("person_id"),
                        rs.getInt("account_id")
                });
            }

            conn.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void clearFields() {
        alertIdField.setText("");
        alertTypeBox.setSelectedIndex(0);
        alertDateField.setText("");
        alertTimeField.setText("");
        severityBox.setSelectedIndex(0);
        statusBox.setSelectedIndex(0);
        descriptionField.setText("");
        personIdField.setText("");
        accountIdField.setText("");
    }
}