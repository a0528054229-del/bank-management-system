package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;

public class CreateCardForm extends JFrame {

    JLabel titleLabel;

    JLabel accountIdLabel;
    JLabel cardTypeLabel;
    JLabel limitLabel;

    JTextField accountIdField;
    JTextField limitField;

    JComboBox<String> cardTypeBox;

    JButton createButton;
    JButton backButton;

    JPanel panel;

    public CreateCardForm(int userId) {

        setTitle("CREATE CARD");

        setSize(950, 650);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(
                new Color(225, 235, 250)
        );

        titleLabel =
                new JLabel("CREATE NEW BANK CARD");

        titleLabel.setBounds(
                220,
                30,
                500,
                45
        );

        titleLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        34
                )
        );

        titleLabel.setForeground(
                new Color(10, 40, 90)
        );

        add(titleLabel);

        panel =
                new JPanel();

        panel.setLayout(null);

        panel.setBounds(
                70,
                110,
                800,
                380
        );

        panel.setBackground(
                Color.WHITE
        );

        panel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(10, 40, 90),
                        3
                )
        );

        add(panel);

        accountIdLabel =
                new JLabel("ACCOUNT ID");

        accountIdLabel.setBounds(
                50,
                50,
                220,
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
                new Color(10, 40, 90)
        );

        panel.add(accountIdLabel);

        accountIdField =
                new JTextField();

        accountIdField.setBounds(
                300,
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

        panel.add(accountIdField);

        cardTypeLabel =
                new JLabel("CARD TYPE");

        cardTypeLabel.setBounds(
                50,
                140,
                220,
                35
        );

        cardTypeLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        cardTypeLabel.setForeground(
                new Color(10, 40, 90)
        );

        panel.add(cardTypeLabel);

        String[] types = {
                "VISA ONLINE",
                "VISA GOLD",
                "VISA CLASSIC",
                "MASTER CARD",
                "DEBIT CARD",
                "SHOPPING CARD"
        };

        cardTypeBox =
                new JComboBox<>(types);

        cardTypeBox.setBounds(
                300,
                140,
                300,
                42
        );

        cardTypeBox.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        17
                )
        );

        panel.add(cardTypeBox);

        limitLabel =
                new JLabel("CARD AMOUNT");

        limitLabel.setBounds(
                50,
                230,
                220,
                35
        );

        limitLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        limitLabel.setForeground(
                new Color(10, 40, 90)
        );

        panel.add(limitLabel);

        limitField =
                new JTextField();

        limitField.setBounds(
                300,
                230,
                300,
                42
        );

        limitField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        panel.add(limitField);

        createButton =
                new JButton("CREATE CARD");

        createButton.setBounds(
                200,
                540,
                240,
                50
        );

        createButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        createButton.setBackground(
                new Color(45, 85, 170)
        );

        createButton.setForeground(
                Color.WHITE
        );

        createButton.setFocusPainted(false);

        add(createButton);

        backButton =
                new JButton("BACK");

        backButton.setBounds(
                520,
                540,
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
                new Color(10, 40, 90)
        );

        backButton.setForeground(
                Color.WHITE
        );

        backButton.setFocusPainted(false);

        add(backButton);

        createButton.addActionListener(e -> {

            createCard(userId);

        });

        backButton.addActionListener(e -> {

            dispose();

        });

        setVisible(true);
    }

    private void createCard(int userId) {

        Connection conn = null;

        try {

            if (
                    accountIdField.getText().trim().isEmpty()
                            ||
                            limitField.getText().trim().isEmpty()
            ) {

                JOptionPane.showMessageDialog(
                        null,
                        "PLEASE FILL ALL FIELDS!"
                );

                return;
            }

            int accountId =
                    Integer.parseInt(
                            accountIdField.getText().trim()
                    );

            double cardAmount =
                    Double.parseDouble(
                            limitField.getText().trim()
                    );

            if (cardAmount <= 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "CARD AMOUNT MUST BE GREATER THAN 0!"
                );

                return;
            }

            if (cardAmount > 2000) {

                JOptionPane.showMessageDialog(
                        null,
                        "YOU CANNOT ADD MORE THAN 2000 ILS TO THE CARD AT ONE TIME!"
                );

                return;
            }

            conn =
                    DatabaseConnection.connect();

            conn.setAutoCommit(false);

            String checkSql =
                    "SELECT balance " +
                            "FROM Account " +
                            "WHERE account_id = ? " +
                            "AND user_id = ? " +
                            "FOR UPDATE";

            PreparedStatement checkPs =
                    conn.prepareStatement(checkSql);

            checkPs.setInt(
                    1,
                    accountId
            );

            checkPs.setInt(
                    2,
                    userId
            );

            ResultSet rs =
                    checkPs.executeQuery();

            if (!rs.next()) {

                conn.rollback();

                JOptionPane.showMessageDialog(
                        null,
                        "ACCOUNT NOT FOUND FOR THIS USER!"
                );

                return;
            }

            double accountBalance =
                    rs.getDouble("balance");

            if (cardAmount > accountBalance) {

                conn.rollback();

                JOptionPane.showMessageDialog(
                        null,
                        "NOT ENOUGH BALANCE! YOUR ACCOUNT BALANCE IS: "
                                + accountBalance
                                + " ILS"
                );

                return;
            }

            Random random =
                    new Random();

            int cardId =
                    10000 + random.nextInt(90000);

            String cardNumber =
                    "4587-"
                            +
                            (1000 + random.nextInt(9000))
                            +
                            "-"
                            +
                            (1000 + random.nextInt(9000))
                            +
                            "-"
                            +
                            (1000 + random.nextInt(9000));

            int cvv =
                    100 + random.nextInt(900);

            String cardType =
                    cardTypeBox
                            .getSelectedItem()
                            .toString();

            String insertCardSql =
                    "INSERT INTO Card " +
                            "(card_id, card_number, card_type, issue_date, expiry_date, cvv, status, daily_limit, card_name, account_id) " +
                            "VALUES (?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement cardPs =
                    conn.prepareStatement(insertCardSql);

            cardPs.setInt(
                    1,
                    cardId
            );

            cardPs.setString(
                    2,
                    cardNumber
            );

            cardPs.setString(
                    3,
                    cardType
            );

            cardPs.setDate(
                    4,
                    new java.sql.Date(
                            System.currentTimeMillis()
                    )
            );

            cardPs.setDate(
                    5,
                    java.sql.Date.valueOf(
                            java.time.LocalDate.now().plusYears(4)
                    )
            );

            cardPs.setInt(
                    6,
                    cvv
            );

            cardPs.setString(
                    7,
                    "active"
            );

            cardPs.setDouble(
                    8,
                    cardAmount
            );

            cardPs.setString(
                    9,
                    "BS BANK"
            );

            cardPs.setInt(
                    10,
                    accountId
            );

            cardPs.executeUpdate();

            String updateAccountSql =
                    "UPDATE Account " +
                            "SET balance = balance - ? " +
                            "WHERE account_id = ? " +
                            "AND user_id = ?";

            PreparedStatement accountPs =
                    conn.prepareStatement(updateAccountSql);

            accountPs.setDouble(
                    1,
                    cardAmount
            );

            accountPs.setInt(
                    2,
                    accountId
            );

            accountPs.setInt(
                    3,
                    userId
            );

            accountPs.executeUpdate();

            String updateUserSql =
                    "UPDATE User " +
                            "SET total_balance = total_balance - ? " +
                            "WHERE user_id = ?";

            PreparedStatement userPs =
                    conn.prepareStatement(updateUserSql);

            userPs.setDouble(
                    1,
                    cardAmount
            );

            userPs.setInt(
                    2,
                    userId
            );

            userPs.executeUpdate();

            conn.commit();

            JOptionPane.showMessageDialog(
                    null,
                    "CARD CREATED SUCCESSFULLY!\n"
                            +
                            "CARD AMOUNT: "
                            +
                            cardAmount
                            +
                            " ILS\n"
                            +
                            "AMOUNT HAS BEEN DEDUCTED FROM YOUR ACCOUNT."
            );

            accountIdField.setText("");

            limitField.setText("");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ACCOUNT ID AND CARD AMOUNT MUST BE NUMBERS!"
            );

        } catch (Exception ex) {

            try {

                if (conn != null) {

                    conn.rollback();
                }

            } catch (Exception rollbackEx) {

                rollbackEx.printStackTrace();
            }

            JOptionPane.showMessageDialog(
                    null,
                    ex.getMessage()
            );

        } finally {

            try {

                if (conn != null) {

                    conn.setAutoCommit(true);
                    conn.close();
                }

            } catch (Exception closeEx) {

                closeEx.printStackTrace();
            }
        }
    }
}