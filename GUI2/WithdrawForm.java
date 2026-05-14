package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class WithdrawForm extends JFrame {

    // =========================
    // COMPONENTS
    // =========================

    JLabel titleLabel;

    JLabel accountIdLabel;

    JLabel amountLabel;

    JTextField accountIdField;

    JTextField amountField;

    JButton withdrawButton;

    JButton backButton;

    JPanel mainPanel;

    // =========================
    // CONSTRUCTOR
    // =========================

    public WithdrawForm(int userId) {

        // =========================
        // FRAME
        // =========================

        setTitle("WITHDRAW MONEY");

        setSize(850,550);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(
                new Color(225,235,250)
        );

        // =========================
        // TITLE
        // =========================

        titleLabel =
                new JLabel("WITHDRAW MONEY");

        titleLabel.setBounds(
                220,
                25,
                450,
                45
        );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        34
                )
        );

        titleLabel.setForeground(
                new Color(10,40,90)
        );

        add(titleLabel);

        // =========================
        // MAIN PANEL
        // =========================

        mainPanel =
                new JPanel();

        mainPanel.setLayout(null);

        mainPanel.setBounds(
                90,
                110,
                650,
                250
        );

        mainPanel.setBackground(
                Color.WHITE
        );

        mainPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(10,40,90),
                        3
                )
        );

        add(mainPanel);

        // =========================
        // ACCOUNT LABEL
        // =========================

        accountIdLabel =
                new JLabel("ACCOUNT ID");

        accountIdLabel.setBounds(
                40,
                50,
                180,
                35
        );

        accountIdLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        accountIdLabel.setForeground(
                new Color(10,40,90)
        );

        mainPanel.add(accountIdLabel);

        // =========================
        // ACCOUNT FIELD
        // =========================

        accountIdField =
                new JTextField();

        accountIdField.setBounds(
                250,
                50,
                300,
                42
        );

        accountIdField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        mainPanel.add(accountIdField);

        // =========================
        // AMOUNT LABEL
        // =========================

        amountLabel =
                new JLabel("AMOUNT");

        amountLabel.setBounds(
                40,
                140,
                180,
                35
        );

        amountLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        amountLabel.setForeground(
                new Color(10,40,90)
        );

        mainPanel.add(amountLabel);

        // =========================
        // AMOUNT FIELD
        // =========================

        amountField =
                new JTextField();

        amountField.setBounds(
                250,
                140,
                300,
                42
        );

        amountField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        mainPanel.add(amountField);

        // =========================
        // WITHDRAW BUTTON
        // =========================

        withdrawButton =
                new JButton("WITHDRAW");

        withdrawButton.setBounds(
                180,
                410,
                190,
                50
        );

        withdrawButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        withdrawButton.setBackground(
                new Color(190,70,70)
        );

        withdrawButton.setForeground(
                Color.WHITE
        );

        withdrawButton.setFocusPainted(false);

        add(withdrawButton);

        // =========================
        // BACK BUTTON
        // =========================

        backButton =
                new JButton("BACK");

        backButton.setBounds(
                450,
                410,
                160,
                50
        );

        backButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        backButton.setBackground(
                new Color(10,40,90)
        );

        backButton.setForeground(
                Color.WHITE
        );

        backButton.setFocusPainted(false);

        add(backButton);

        // =========================
        // WITHDRAW ACTION
        // =========================

        withdrawButton.addActionListener(e -> {

            try {

                // =========================
                // GET VALUES
                // =========================

                int accountId =
                        Integer.parseInt(
                                accountIdField.getText()
                        );

                double amount =
                        Double.parseDouble(
                                amountField.getText()
                        );

                // =========================
                // VALIDATION
                // =========================

                if (amount <= 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "INVALID AMOUNT!"
                    );

                    return;
                }

                // =========================
                // CONFIRM
                // =========================

                int confirm =
                        JOptionPane.showConfirmDialog(
                                null,
                                "ARE YOU SURE YOU WANT TO WITHDRAW ?",
                                "CONFIRM",
                                JOptionPane.YES_NO_OPTION
                        );

                if (confirm != JOptionPane.YES_OPTION) {

                    return;
                }

                // =========================
                // DATABASE CONNECTION
                // =========================

                Connection conn =
                        DatabaseConnection.connect();

                // =========================
                // CHECK ACCOUNT
                // =========================

                String checkSql =
                        "SELECT * FROM Account " +
                                "WHERE account_id = ? " +
                                "AND user_id = ?";

                PreparedStatement checkPs =
                        conn.prepareStatement(checkSql);

                checkPs.setInt(1, accountId);

                checkPs.setInt(2, userId);

                ResultSet rs =
                        checkPs.executeQuery();

                if (!rs.next()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "ACCOUNT NOT FOUND!"
                    );

                    conn.close();

                    return;
                }

                // =========================
                // CURRENT BALANCE
                // =========================

                double oldBalance =
                        rs.getDouble("balance");

                if (amount > oldBalance) {

                    JOptionPane.showMessageDialog(
                            null,
                            "INSUFFICIENT BALANCE!"
                    );

                    conn.close();

                    return;
                }

                double newBalance =
                        oldBalance - amount;

                // =========================
                // UPDATE ACCOUNT
                // =========================

                String updateAccountSql =
                        "UPDATE Account " +
                                "SET balance = ? " +
                                "WHERE account_id = ?";

                PreparedStatement updateAccountPs =
                        conn.prepareStatement(updateAccountSql);

                updateAccountPs.setDouble(
                        1,
                        newBalance
                );

                updateAccountPs.setInt(
                        2,
                        accountId
                );

                updateAccountPs.executeUpdate();

                // =========================
                // UPDATE USER
                // =========================

                String updateUserSql =
                        "UPDATE User " +
                                "SET total_balance = total_balance - ? " +
                                "WHERE user_id = ?";

                PreparedStatement updateUserPs =
                        conn.prepareStatement(updateUserSql);

                updateUserPs.setDouble(
                        1,
                        amount
                );

                updateUserPs.setInt(
                        2,
                        userId
                );

                updateUserPs.executeUpdate();

                // =========================
                // INSERT ACCOUNT TRANSACTION
                // =========================

                int transactionId =
                        (int)(Math.random() * 100000);

                String transactionSql =
                        "INSERT INTO AccountTransaction " +
                                "(transaction_id, amount, transaction_type, transaction_date, transaction_time, status, account_id, balance_after, description, reference_number) " +
                                "VALUES (?,?,?,?,?,?,?,?,?,?)";

                PreparedStatement transactionPs =
                        conn.prepareStatement(transactionSql);

                transactionPs.setInt(
                        1,
                        transactionId
                );

                transactionPs.setDouble(
                        2,
                        amount
                );

                transactionPs.setString(
                        3,
                        "withdraw"
                );

                transactionPs.setDate(
                        4,
                        new java.sql.Date(
                                System.currentTimeMillis()
                        )
                );

                transactionPs.setTime(
                        5,
                        new java.sql.Time(
                                System.currentTimeMillis()
                        )
                );

                transactionPs.setString(
                        6,
                        "completed"
                );

                transactionPs.setInt(
                        7,
                        accountId
                );

                transactionPs.setDouble(
                        8,
                        newBalance
                );

                transactionPs.setString(
                        9,
                        "Money Withdraw"
                );

                transactionPs.setString(
                        10,
                        "REF" + transactionId
                );

                transactionPs.executeUpdate();

                // =========================
                // INSERT HISTORY
                // =========================

                int historyId =
                        (int)(Math.random() * 100000);

                String historySql =
                        "INSERT INTO TransactionHistory " +
                                "(history_id, generated_date, period, total_transactions, total_amount, account_id) " +
                                "VALUES (?,?,?,?,?,?)";

                PreparedStatement historyPs =
                        conn.prepareStatement(historySql);

                historyPs.setInt(
                        1,
                        historyId
                );

                historyPs.setDate(
                        2,
                        new java.sql.Date(
                                System.currentTimeMillis()
                        )
                );

                historyPs.setString(
                        3,
                        "Withdraw"
                );

                historyPs.setInt(
                        4,
                        1
                );

                historyPs.setDouble(
                        5,
                        amount
                );

                historyPs.setInt(
                        6,
                        accountId
                );

                historyPs.executeUpdate();

                // =========================
                // CLOSE CONNECTION
                // =========================

                conn.close();

                // =========================
                // SUCCESS
                // =========================

                JOptionPane.showMessageDialog(
                        null,
                        "WITHDRAW COMPLETED SUCCESSFULLY!"
                );

                accountIdField.setText("");

                amountField.setText("");

            }

            catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage()
                );
            }
        });

        // =========================
        // BACK ACTION
        // =========================

        backButton.addActionListener(e -> {

            dispose();

        });

        // =========================
        // SHOW FRAME
        // =========================

        setVisible(true);
    }
}