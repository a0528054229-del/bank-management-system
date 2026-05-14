package GUI2;

import javax.swing.*;
import java.awt.*;

public class TransactionForm extends JFrame {

    // =========================
    // COMPONENTS
    // =========================

    JLabel titleLabel;

    JLabel subtitleLabel;

    JLabel imageLabel;

    JPanel mainPanel;

    JPanel buttonsPanel;

    JButton depositButton;

    JButton withdrawButton;

    JButton transferButton;

    JButton backButton;

    // =========================
    // CONSTRUCTOR
    // =========================

    public TransactionForm(int userId) {

        // =========================
        // FRAME
        // =========================

        setTitle("BS BANK TRANSACTIONS");

        setSize(1000,700);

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
                new JLabel(
                        "TRANSACTION CENTER"
                );

        titleLabel.setBounds(
                270,
                20,
                450,
                45
        );

        titleLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        36
                )
        );

        titleLabel.setForeground(
                new Color(10,40,90)
        );

        add(titleLabel);

        // =========================
        // SUBTITLE
        // =========================

        subtitleLabel =
                new JLabel(
                        "FAST • SAFE • SECURE BANKING"
                );

        subtitleLabel.setBounds(
                300,
                70,
                400,
                30
        );

        subtitleLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        subtitleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        subtitleLabel.setForeground(
                new Color(70,100,150)
        );

        add(subtitleLabel);

        // =========================
        // MAIN PANEL
        // =========================

        mainPanel =
                new JPanel();

        mainPanel.setLayout(null);

        mainPanel.setBounds(
                40,
                120,
                900,
                430
        );

        mainPanel.setBackground(
                new Color(210,225,245)
        );

        mainPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(10,40,90),
                        3
                )
        );

        add(mainPanel);

        // =========================
        // BUTTONS PANEL
        // =========================

        buttonsPanel =
                new JPanel();

        buttonsPanel.setLayout(null);

        buttonsPanel.setBounds(
                20,
                20,
                350,
                390
        );

        buttonsPanel.setBackground(
                new Color(225,235,250)
        );

        mainPanel.add(buttonsPanel);

        // =========================
        // DEPOSIT BUTTON
        // =========================

        depositButton =
                new JButton(
                        "DEPOSIT MONEY"
                );

        depositButton.setBounds(
                40,
                35,
                270,
                65
        );

        depositButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        21
                )
        );

        depositButton.setBackground(
                new Color(50,150,90)
        );

        depositButton.setForeground(
                Color.WHITE
        );

        depositButton.setFocusPainted(false);

        buttonsPanel.add(depositButton);

        // =========================
        // WITHDRAW BUTTON
        // =========================

        withdrawButton =
                new JButton(
                        "WITHDRAW MONEY"
                );

        withdrawButton.setBounds(
                40,
                135,
                270,
                65
        );

        withdrawButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        21
                )
        );

        withdrawButton.setBackground(
                new Color(190,70,70)
        );

        withdrawButton.setForeground(
                Color.WHITE
        );

        withdrawButton.setFocusPainted(false);

        buttonsPanel.add(withdrawButton);

        // =========================
        // TRANSFER BUTTON
        // =========================

        transferButton =
                new JButton(
                        "TRANSFER MONEY"
                );

        transferButton.setBounds(
                40,
                235,
                270,
                65
        );

        transferButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        21
                )
        );

        transferButton.setBackground(
                new Color(60,110,200)
        );

        transferButton.setForeground(
                Color.WHITE
        );

        transferButton.setFocusPainted(false);

        buttonsPanel.add(transferButton);

        // =========================
        // IMAGE
        // =========================

        ImageIcon imageIcon =
                new ImageIcon(
                        "src/images/logo.png"
                );

        Image image =
                imageIcon.getImage().getScaledInstance(
                        470,
                        390,
                        Image.SCALE_SMOOTH
                );

        imageIcon =
                new ImageIcon(image);

        imageLabel =
                new JLabel(imageIcon);

        imageLabel.setBounds(
                400,
                20,
                470,
                390
        );

        mainPanel.add(imageLabel);

        // =========================
        // BACK BUTTON
        // =========================

        backButton =
                new JButton(
                        "BACK"
                );

        backButton.setBounds(
                410,
                570,
                170,
                42
        );

        backButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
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
        // BUTTON ACTIONS
        // =========================

        depositButton.addActionListener(e -> {

            new DepositForm(userId);

        });

        withdrawButton.addActionListener(e -> {

            new WithdrawForm(userId);

        });

        transferButton.addActionListener(e -> {

            new TransferForm(userId);

        });

        // =========================
        // BACK BUTTON ACTION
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