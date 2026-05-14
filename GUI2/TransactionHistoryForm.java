package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionHistoryForm extends JFrame {

    // =========================
    // COMPONENTS
    // =========================

    JLabel titleLabel;

    JLabel subtitleLabel;

    JTable historyTable;

    DefaultTableModel model;

    JScrollPane scrollPane;

    JButton refreshButton;

    JButton backButton;

    JPanel topPanel;

    JPanel mainPanel;

    // =========================
    // CONSTRUCTOR
    // =========================

    public TransactionHistoryForm(int userId) {

        // =========================
        // FRAME
        // =========================

        setTitle("BS BANK - TRANSACTION HISTORY");

        setSize(1100,700);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(
                new Color(225,235,250)
        );

        // =========================
        // TOP PANEL
        // =========================

        topPanel =
                new JPanel();

        topPanel.setLayout(null);

        topPanel.setBounds(
                0,
                0,
                1100,
                110
        );

        topPanel.setBackground(
                new Color(25,65,140)
        );

        add(topPanel);

        // =========================
        // TITLE
        // =========================

        titleLabel =
                new JLabel(
                        "TRANSACTION HISTORY"
                );

        titleLabel.setBounds(
                300,
                15,
                500,
                40
        );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        34
                )
        );

        titleLabel.setForeground(
                Color.WHITE
        );

        topPanel.add(titleLabel);

        // =========================
        // SUBTITLE
        // =========================

        subtitleLabel =
                new JLabel(
                        "VIEW ALL ACCOUNT OPERATIONS"
                );

        subtitleLabel.setBounds(
                340,
                60,
                450,
                25
        );

        subtitleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        subtitleLabel.setForeground(
                new Color(220,235,255)
        );

        topPanel.add(subtitleLabel);

        // =========================
        // MAIN PANEL
        // =========================

        mainPanel =
                new JPanel();

        mainPanel.setLayout(null);

        mainPanel.setBounds(
                30,
                130,
                1020,
                470
        );

        mainPanel.setBackground(
                Color.WHITE
        );

        mainPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(25,65,140),
                        3
                )
        );

        add(mainPanel);

        // =========================
        // TABLE MODEL
        // =========================

        model =
                new DefaultTableModel();

        model.addColumn("History ID");

        model.addColumn("Generated Date");

        model.addColumn("Period");

        model.addColumn("Transactions");

        model.addColumn("Total Amount");

        model.addColumn("Account ID");

        // =========================
        // TABLE
        // =========================

        historyTable =
                new JTable(model);

        historyTable.setRowHeight(40);

        historyTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        historyTable.getTableHeader().setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        16
                )
        );

        historyTable.getTableHeader().setBackground(
                new Color(25,65,140)
        );

        historyTable.getTableHeader().setForeground(
                Color.WHITE
        );

        historyTable.setSelectionBackground(
                new Color(180,210,255)
        );

        historyTable.setSelectionForeground(
                Color.BLACK
        );

        // =========================
        // SCROLL PANE
        // =========================

        scrollPane =
                new JScrollPane(historyTable);

        scrollPane.setBounds(
                20,
                20,
                980,
                360
        );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(25,65,140),
                        2
                )
        );

        mainPanel.add(scrollPane);

        // =========================
        // LOAD DATA
        // =========================

        loadHistory(userId);

        // =========================
        // REFRESH BUTTON
        // =========================

        refreshButton =
                new JButton(
                        "REFRESH"
                );

        refreshButton.setBounds(
                240,
                400,
                220,
                45
        );

        refreshButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        refreshButton.setBackground(
                new Color(60,140,90)
        );

        refreshButton.setForeground(
                Color.WHITE
        );

        refreshButton.setFocusPainted(false);

        mainPanel.add(refreshButton);

        // =========================
        // BACK BUTTON
        // =========================

        backButton =
                new JButton(
                        "BACK"
                );

        backButton.setBounds(
                560,
                400,
                220,
                45
        );

        backButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        backButton.setBackground(
                new Color(25,65,140)
        );

        backButton.setForeground(
                Color.WHITE
        );

        backButton.setFocusPainted(false);

        mainPanel.add(backButton);

        // =========================
        // REFRESH ACTION
        // =========================

        refreshButton.addActionListener(e -> {

            loadHistory(userId);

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

    // =========================
    // LOAD HISTORY
    // =========================

    private void loadHistory(int userId) {

        model.setRowCount(0);

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // YOUR DATABASE TABLE
            // transactionhistory
            // =========================

            String sql =
                    "SELECT * FROM transactionhistory " +
                            "WHERE account_id IN " +
                            "(SELECT account_id FROM account WHERE user_id = ?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                model.addRow(new Object[] {

                        rs.getInt("history_id"),

                        rs.getDate("generated_date"),

                        rs.getString("period"),

                        rs.getInt("total_transactions"),

                        rs.getDouble("total_amount") + " $",

                        rs.getInt("account_id")
                });
            }

            // =========================
            // NO DATA
            // =========================

            if (!found) {

                model.addRow(new Object[] {

                        "-",
                        "-",
                        "NO HISTORY FOUND",
                        "-",
                        "-",
                        "-"
                });
            }

            conn.close();

        }

        catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
}