package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ManagerDashboard extends JFrame {

    JLabel titleLabel;
    JLabel subtitleLabel;

    JLabel usersCard;
    JLabel accountsCard;
    JLabel alertsCard;
    JLabel reportsCard;

    JButton employeeButton;
    JButton customerButton;
    JButton transactionButton;
    JButton reportsButton;
    JButton alertsButton;
    JButton logoutButton;

    public ManagerDashboard() {

        setTitle("Manager Dashboard");
        setSize(1100, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(225, 238, 250));

        titleLabel = new JLabel("Manager Dashboard");
        titleLabel.setBounds(350, 30, 500, 45);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 34));
        titleLabel.setForeground(new Color(25, 65, 120));
        add(titleLabel);

        subtitleLabel = new JLabel("Modern Banking Operations Management System");
        subtitleLabel.setBounds(330, 75, 600, 30);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitleLabel.setForeground(new Color(70, 100, 140));
        add(subtitleLabel);

        usersCard = createCard("Total Users", getCount("User"));
        usersCard.setBounds(80, 140, 220, 100);
        add(usersCard);

        accountsCard = createCard("Total Accounts", getCount("Account"));
        accountsCard.setBounds(320, 140, 220, 100);
        add(accountsCard);

        alertsCard = createCard("Security Alerts", getCount("SecurityAlert"));
        alertsCard.setBounds(560, 140, 220, 100);
        add(alertsCard);

        reportsCard = createCard("Reports", getCount("Reports"));
        reportsCard.setBounds(800, 140, 220, 100);
        add(reportsCard);

        employeeButton = createButton("Employee Management");
        employeeButton.setBounds(130, 310, 260, 60);
        add(employeeButton);

        customerButton = createButton("Customer Overview");
        customerButton.setBounds(420, 310, 260, 60);
        add(customerButton);

        transactionButton = createButton("Transaction Monitoring");
        transactionButton.setBounds(710, 310, 260, 60);
        add(transactionButton);

        reportsButton = createButton("Reports");
        reportsButton.setBounds(190, 410, 260, 60);
        add(reportsButton);



        alertsButton = createButton("Security Alerts");
        alertsButton.setBounds(610, 410, 260, 60);
        add(alertsButton);

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(460, 540, 180, 50);
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logoutButton.setBackground(new Color(70, 120, 190));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        add(logoutButton);

        employeeButton.addActionListener(e -> {
            dispose();
            new EmployeeManagementForm().setVisible(true);
        });

        customerButton.addActionListener(e -> {
            dispose();
            new CustomerOverview().setVisible(true);
        });

        transactionButton.addActionListener(e -> {
            dispose();
            new TransactionMonitoring().setVisible(true);
        });

        reportsButton.addActionListener(e -> {
            dispose();
            new ReportsForm().setVisible(true);
        });


        alertsButton.addActionListener(e -> {
            dispose();
            new SecurityAlertManagement().setVisible(true);
        });

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });
    }

    private JLabel createCard(String title, int value) {

        JLabel card = new JLabel(
                "<html><center>" +
                        title +
                        "<br><span style='font-size:28px;'>" +
                        value +
                        "</span></center></html>",
                SwingConstants.CENTER
        );

        card.setOpaque(true);
        card.setBackground(new Color(190, 215, 240));
        card.setForeground(new Color(20, 60, 110));
        card.setFont(new Font("Segoe UI", Font.BOLD, 18));
        card.setBorder(BorderFactory.createLineBorder(new Color(120, 160, 210), 2));

        return card;
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setBackground(new Color(120, 170, 220));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(80, 130, 190), 2));

        return button;
    }

    private int getCount(String tableName) {

        int count = 0;

        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT COUNT(*) FROM " + tableName;

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
}