package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class TransactionMonitoring extends JFrame {

    JTextField monitoringIdField, monitoringDateField, monitoringTimeField;
    JTextField monitoredByField, transactionIdField;
    JTextField flagReasonField, actionTakenField, riskLevelField;

    JComboBox<String> statusBox, flagReasonBox, actionTakenBox, riskLevelBox;

    JTable table;
    DefaultTableModel model;

    public TransactionMonitoring() {

        setTitle("Transaction Monitoring Management");
        setSize(1450, 820);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(225, 238, 250));

        JLabel title = new JLabel("Transaction Monitoring Management");
        title.setBounds(400, 25, 800, 50);
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(new Color(20, 60, 130));
        add(title);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 15);

        addLabel("Monitoring ID", 70, 120, labelFont);
        monitoringIdField = addField(260, 120, fieldFont);

        addLabel("Monitoring Date", 70, 175, labelFont);
        monitoringDateField = addField(260, 175, fieldFont);

        addLabel("Monitoring Time", 70, 230, labelFont);
        monitoringTimeField = addField(260, 230, fieldFont);

        addLabel("Status", 70, 285, labelFont);
        statusBox = new JComboBox<>(new String[]{"Flagged", "Approved", "Rejected"});
        statusBox.setBounds(260, 285, 330, 35);
        statusBox.setFont(fieldFont);
        add(statusBox);

        addLabel("Flag Reason", 680, 120, labelFont);
        flagReasonBox = new JComboBox<>(new String[]{"Large Transfer", "Suspicious Activity", "Other"});
        flagReasonBox.setBounds(880, 120, 330, 35);
        flagReasonBox.setFont(fieldFont);
        add(flagReasonBox);

        addLabel("Action Taken", 680, 175, labelFont);
        actionTakenBox = new JComboBox<>(new String[]{"Review Required", "Approved", "Denied"});
        actionTakenBox.setBounds(880, 175, 330, 35);
        actionTakenBox.setFont(fieldFont);
        add(actionTakenBox);

        addLabel("Risk Level", 680, 230, labelFont);
        riskLevelBox = new JComboBox<>(new String[]{"High", "Medium", "Low"});
        riskLevelBox.setBounds(880, 230, 330, 35);
        riskLevelBox.setFont(fieldFont);
        add(riskLevelBox);

        addLabel("Monitored By", 680, 285, labelFont);
        monitoredByField = addField(880, 285, fieldFont);

        addLabel("Transaction ID", 680, 340, labelFont);
        transactionIdField = addField(880, 340, fieldFont);

        JButton addBtn = createButton("Add");
        addBtn.setBounds(1220, 120, 160, 45);
        add(addBtn);

        JButton updateBtn = createButton("Update");
        updateBtn.setBounds(1220, 180, 160, 45);
        add(updateBtn);

        JButton deleteBtn = createButton("Delete");
        deleteBtn.setBounds(1220, 240, 160, 45);
        add(deleteBtn);

        JButton searchBtn = createButton("Search");
        searchBtn.setBounds(1220, 300, 160, 45);
        add(searchBtn);

        JButton viewBtn = createButton("View All");
        viewBtn.setBounds(1220, 360, 160, 45);
        add(viewBtn);

        JButton clearBtn = createButton("Clear");
        clearBtn.setBounds(1220, 420, 160, 45);
        add(clearBtn);

        JButton backBtn = createButton("Back");
        backBtn.setBounds(1220, 480, 160, 45);
        add(backBtn);

        model = new DefaultTableModel() {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.setColumnIdentifiers(new String[]{
                "Monitoring ID",
                "Date",
                "Time",
                "Status",
                "Flag Reason",
                "Action Taken",
                "Risk Level",
                "Monitored By",
                "Transaction ID"
        });

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(50, 560, 1350, 180);
        add(pane);

        addBtn.addActionListener(e -> addRecord());
        updateBtn.addActionListener(e -> updateRecord());
        deleteBtn.addActionListener(e -> deleteRecord());
        searchBtn.addActionListener(e -> searchRecord());
        viewBtn.addActionListener(e -> loadTable());
        clearBtn.addActionListener(e -> clearFields());

        backBtn.addActionListener(e -> {
            dispose();
            new ManagerDashboard().setVisible(true);
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();

                monitoringIdField.setText(model.getValueAt(row, 0).toString());
                monitoringDateField.setText(model.getValueAt(row, 1).toString());
                monitoringTimeField.setText(model.getValueAt(row, 2).toString());
                statusBox.setSelectedItem(model.getValueAt(row, 3).toString());
                flagReasonBox.setSelectedItem(model.getValueAt(row, 4).toString());
                actionTakenBox.setSelectedItem(model.getValueAt(row, 5).toString());
                riskLevelBox.setSelectedItem(model.getValueAt(row, 6).toString());
                monitoredByField.setText(model.getValueAt(row, 7).toString());
                transactionIdField.setText(model.getValueAt(row, 8).toString());
            }
        });

        loadTable();
    }

    private void addLabel(String text, int x, int y, Font font) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 180, 30);
        label.setFont(font);
        label.setForeground(new Color(20, 60, 130));
        add(label);
    }

    private JTextField addField(int x, int y, Font font) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 330, 35);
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

    private void addRecord() {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "INSERT INTO TransactionMonitoring (monitoring_id, monitoring_date, monitoring_time, status, flag_reason, action_taken, risk_level, monitored_by, transaction_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(monitoringIdField.getText()));
            ps.setDate(2, Date.valueOf(monitoringDateField.getText()));
            ps.setTime(3, Time.valueOf(monitoringTimeField.getText()));
            ps.setString(4, statusBox.getSelectedItem().toString());
            ps.setString(5, flagReasonBox.getSelectedItem().toString());
            ps.setString(6, actionTakenBox.getSelectedItem().toString());
            ps.setString(7, riskLevelBox.getSelectedItem().toString());
            ps.setInt(8, Integer.parseInt(monitoredByField.getText()));
            ps.setInt(9, Integer.parseInt(transactionIdField.getText()));

            ps.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Monitoring Record Added Successfully");
            loadTable();
            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void updateRecord() {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "UPDATE TransactionMonitoring SET monitoring_date=?, monitoring_time=?, status=?, flag_reason=?, action_taken=?, risk_level=?, monitored_by=?, transaction_id=? WHERE monitoring_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDate(1, Date.valueOf(monitoringDateField.getText()));
            ps.setTime(2, Time.valueOf(monitoringTimeField.getText()));
            ps.setString(3, statusBox.getSelectedItem().toString());
            ps.setString(4, flagReasonBox.getSelectedItem().toString());
            ps.setString(5, actionTakenBox.getSelectedItem().toString());
            ps.setString(6, riskLevelBox.getSelectedItem().toString());
            ps.setInt(7, Integer.parseInt(monitoredByField.getText()));
            ps.setInt(8, Integer.parseInt(transactionIdField.getText()));
            ps.setInt(9, Integer.parseInt(monitoringIdField.getText()));

            int rows = ps.executeUpdate();
            conn.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Monitoring Record Updated Successfully");
                loadTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Monitoring Record Not Found");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void deleteRecord() {
        try {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure?", "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            Connection conn = DatabaseConnection.connect();

            String sql = "DELETE FROM TransactionMonitoring WHERE monitoring_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(monitoringIdField.getText()));

            int rows = ps.executeUpdate();
            conn.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Monitoring Record Deleted Successfully");
                loadTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Monitoring Record Not Found");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void searchRecord() {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT * FROM TransactionMonitoring WHERE monitoring_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(monitoringIdField.getText()));

            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            if (rs.next()) {
                monitoringIdField.setText(String.valueOf(rs.getInt("monitoring_id")));
                monitoringDateField.setText(rs.getDate("monitoring_date").toString());
                monitoringTimeField.setText(rs.getTime("monitoring_time").toString());
                statusBox.setSelectedItem(rs.getString("status"));
                flagReasonField.setText(rs.getString("flag_reason"));
                actionTakenField.setText(rs.getString("action_taken"));
                riskLevelField.setText(rs.getString("risk_level"));
                monitoredByField.setText(String.valueOf(rs.getInt("monitored_by")));
                transactionIdField.setText(String.valueOf(rs.getInt("transaction_id")));


                model.addRow(new Object[]{
                        rs.getInt("monitoring_id"),
                        rs.getDate("monitoring_date"),
                        rs.getTime("monitoring_time"),
                        rs.getString("status"),
                        rs.getString("flag_reason"),
                        rs.getString("action_taken"),
                        rs.getString("risk_level"),
                        rs.getInt("monitored_by"),
                        rs.getInt("transaction_id")
                });
            } else {
                JOptionPane.showMessageDialog(this, "Monitoring Record Not Found");
            }

            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadTable() {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT * FROM TransactionMonitoring ORDER BY monitoring_id";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("monitoring_id"),
                        rs.getDate("monitoring_date"),
                        rs.getTime("monitoring_time"),
                        rs.getString("status"),
                        rs.getString("flag_reason"),
                        rs.getString("action_taken"),
                        rs.getString("risk_level"),
                        rs.getInt("monitored_by"),
                        rs.getInt("transaction_id")
                });
            }

            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void clearFields() {
        monitoringIdField.setText("");
        monitoringDateField.setText("");
        monitoringTimeField.setText("");
        flagReasonField.setText("");
        actionTakenField.setText("");
        riskLevelField.setText("");
        monitoredByField.setText("");
        transactionIdField.setText("");
    }
}