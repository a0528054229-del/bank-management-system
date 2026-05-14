package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransferForm extends JFrame {

    // =========================
    // COMPONENTS
    // =========================

    JLabel titleLabel;

    JLabel fromAccountLabel;

    JLabel toAccountLabel;

    JLabel amountLabel;

    JTextField fromAccountField;

    JTextField toAccountField;

    JTextField amountField;

    JButton transferButton;

    JButton backButton;

    JPanel mainPanel;

    // =========================
    // CONSTRUCTOR
    // =========================

    public TransferForm(int userId) {

        // =========================
        // FRAME
        // =========================

        setTitle("TRANSFER MONEY");

        setSize(950,620);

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
                new JLabel("TRANSFER MONEY");

        titleLabel.setBounds(
                260,
                20,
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
                70,
                100,
                790,
                330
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
        // FROM ACCOUNT LABEL
        // =========================

        fromAccountLabel =
                new JLabel("FROM ACCOUNT");

        fromAccountLabel.setBounds(
                40,
                50,
                220,
                35
        );

        fromAccountLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        fromAccountLabel.setForeground(
                new Color(10,40,90)
        );

        mainPanel.add(fromAccountLabel);

        // =========================
        // FROM ACCOUNT FIELD
        // =========================

        fromAccountField =
                new JTextField();

        fromAccountField.setBounds(
                280,
                50,
                320,
                42
        );

        fromAccountField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        mainPanel.add(fromAccountField);

        // =========================
        // TO ACCOUNT LABEL
        // =========================

        toAccountLabel =
                new JLabel("TO ACCOUNT");

        toAccountLabel.setBounds(
                40,
                130,
                220,
                35
        );

        toAccountLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        toAccountLabel.setForeground(
                new Color(10,40,90)
        );

        mainPanel.add(toAccountLabel);

        // =========================
        // TO ACCOUNT FIELD
        // =========================

        toAccountField =
                new JTextField();

        toAccountField.setBounds(
                280,
                130,
                320,
                42
        );

        toAccountField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        mainPanel.add(toAccountField);

        // =========================
        // AMOUNT LABEL
        // =========================

        amountLabel =
                new JLabel("AMOUNT");

        amountLabel.setBounds(
                40,
                210,
                220,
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
                280,
                210,
                320,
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
        // TRANSFER BUTTON
        // =========================

        transferButton =
                new JButton("TRANSFER");

        transferButton.setBounds(
                220,
                490,
                220,
                50
        );

        transferButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        transferButton.setBackground(
                new Color(60,120,200)
        );

        transferButton.setForeground(
                Color.WHITE
        );

        transferButton.setFocusPainted(false);

        add(transferButton);

        // =========================
        // BACK BUTTON
        // =========================

        backButton =
                new JButton("BACK");

        backButton.setBounds(
                520,
                490,
                180,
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
        // TRANSFER ACTION
        // =========================

        transferButton.addActionListener(e -> {

            try {

                // =========================
                // GET VALUES
                // =========================

                int fromAccount =
                        Integer.parseInt(
                                fromAccountField.getText()
                        );

                int toAccount =
                        Integer.parseInt(
                                toAccountField.getText()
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

                if (fromAccount == toAccount) {

                    JOptionPane.showMessageDialog(
                            null,
                            "CANNOT TRANSFER TO SAME ACCOUNT!"
                    );

                    return;
                }

                int confirm =
                        JOptionPane.showConfirmDialog(
                                null,
                                "ARE YOU SURE YOU WANT TO TRANSFER ?",
                                "CONFIRM",
                                JOptionPane.YES_NO_OPTION
                        );

                if (confirm != JOptionPane.YES_OPTION) {

                    return;
                }

                // =========================
                // CONNECT DATABASE
                // =========================

                Connection conn =
                        DatabaseConnection.connect();

                // =========================
                // CHECK SENDER ACCOUNT
                // =========================

                String senderSql =
                        "SELECT * FROM Account " +
                                "WHERE account_id = ? " +
                                "AND user_id = ?";

                PreparedStatement senderPs =
                        conn.prepareStatement(senderSql);

                senderPs.setInt(1, fromAccount);

                senderPs.setInt(2, userId);

                ResultSet senderRs =
                        senderPs.executeQuery();

                if (!senderRs.next()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "SENDER ACCOUNT NOT FOUND!"
                    );

                    conn.close();

                    return;
                }

                // =========================
                // CHECK RECEIVER ACCOUNT
                // =========================

                String receiverSql =
                        "SELECT * FROM Account " +
                                "WHERE account_id = ?";

                PreparedStatement receiverPs =
                        conn.prepareStatement(receiverSql);

                receiverPs.setInt(1, toAccount);

                ResultSet receiverRs =
                        receiverPs.executeQuery();

                if (!receiverRs.next()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "RECEIVER ACCOUNT NOT FOUND!"
                    );

                    conn.close();

                    return;
                }

                // =========================
                // CURRENT BALANCES
                // =========================

                double senderBalance =
                        senderRs.getDouble("balance");

                double receiverBalance =
                        receiverRs.getDouble("balance");

                if (amount > senderBalance) {

                    JOptionPane.showMessageDialog(
                            null,
                            "INSUFFICIENT BALANCE!"
                    );

                    conn.close();

                    return;
                }

                double newSenderBalance =
                        senderBalance - amount;

                double newReceiverBalance =
                        receiverBalance + amount;

                // =========================
                // UPDATE SENDER ACCOUNT
                // =========================

                String updateSenderSql =
                        "UPDATE Account " +
                                "SET balance = ? " +
                                "WHERE account_id = ?";

                PreparedStatement updateSenderPs =
                        conn.prepareStatement(updateSenderSql);

                updateSenderPs.setDouble(
                        1,
                        newSenderBalance
                );

                updateSenderPs.setInt(
                        2,
                        fromAccount
                );

                updateSenderPs.executeUpdate();

                // =========================
                // UPDATE RECEIVER ACCOUNT
                // =========================

                PreparedStatement updateReceiverPs =
                        conn.prepareStatement(updateSenderSql);

                updateReceiverPs.setDouble(
                        1,
                        newReceiverBalance
                );

                updateReceiverPs.setInt(
                        2,
                        toAccount
                );

                updateReceiverPs.executeUpdate();

                // =========================
                // UPDATE USER BALANCE
                // =========================

                String updateUserSql =
                        "UPDATE User " +
                                "SET total_balance = " +
                                "(SELECT SUM(balance) FROM Account WHERE user_id = ?) " +
                                "WHERE user_id = ?";

                PreparedStatement updateUserPs =
                        conn.prepareStatement(updateUserSql);

                updateUserPs.setInt(
                        1,
                        userId
                );

                updateUserPs.setInt(
                        2,
                        userId
                );

                updateUserPs.executeUpdate();

                // =========================
                // INSERT TRANSACTION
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
                        "transfer"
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
                        fromAccount
                );

                transactionPs.setDouble(
                        8,
                        newSenderBalance
                );

                transactionPs.setString(
                        9,
                        "Transfer To Account : " + toAccount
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
                        "Transfer"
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
                        fromAccount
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
                        "TRANSFER COMPLETED SUCCESSFULLY!"
                );

                fromAccountField.setText("");

                toAccountField.setText("");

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