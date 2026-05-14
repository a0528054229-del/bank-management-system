package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CardsForm extends JFrame {

    // =========================
    // COMPONENTS
    // =========================

    JLabel titleLabel;

    JLabel subtitleLabel;

    JPanel cardsPanel;

    JScrollPane scrollPane;

    JButton backButton;

    JButton refreshButton;

    JPanel topPanel;

    // =========================
    // CONSTRUCTOR
    // =========================

    public CardsForm(int userId) {

        // =========================
        // FRAME
        // =========================

        setTitle("BS BANK - CARDS");

        setSize(1200,750);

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
                1200,
                120
        );

        topPanel.setBackground(
                new Color(20,55,120)
        );

        add(topPanel);

        // =========================
        // TITLE
        // =========================

        titleLabel =
                new JLabel(
                        "MY BANK CARDS"
                );

        titleLabel.setBounds(
                390,
                20,
                450,
                40
        );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        36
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
                        "VIEW ALL YOUR CARDS"
                );

        subtitleLabel.setBounds(
                440,
                65,
                350,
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
        // CARDS PANEL
        // =========================

        cardsPanel =
                new JPanel();

        cardsPanel.setLayout(
                new FlowLayout(
                        FlowLayout.LEFT,
                        30,
                        30
                )
        );

        cardsPanel.setBackground(
                new Color(225,235,250)
        );

        // =========================
        // SCROLL PANE
        // =========================

        scrollPane =
                new JScrollPane(cardsPanel);

        scrollPane.setBounds(
                40,
                140,
                1100,
                470
        );

        scrollPane.setBorder(null);

        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane);

        // =========================
        // LOAD CARDS
        // =========================

        loadCards(userId);

        // =========================
        // REFRESH BUTTON
        // =========================

        refreshButton =
                new JButton(
                        "REFRESH"
                );

        refreshButton.setBounds(
                330,
                640,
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

        add(refreshButton);

        // =========================
        // BACK BUTTON
        // =========================

        backButton =
                new JButton(
                        "BACK"
                );

        backButton.setBounds(
                640,
                640,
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
                new Color(20,55,120)
        );

        backButton.setForeground(
                Color.WHITE
        );

        backButton.setFocusPainted(false);

        add(backButton);

        // =========================
        // BUTTON ACTIONS
        // =========================

        refreshButton.addActionListener(e -> {

            loadCards(userId);

        });

        backButton.addActionListener(e -> {

            dispose();

        });

        // =========================
        // SHOW FRAME
        // =========================

        setVisible(true);
    }

    // =========================
    // LOAD CARDS
    // =========================

    private void loadCards(int userId) {

        cardsPanel.removeAll();

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // YOUR DATABASE TABLE
            // =========================

            String sql =
                    "SELECT * FROM card " +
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

                // =========================
                // CARD PANEL
                // =========================

                JPanel cardPanel =
                        new JPanel();

                cardPanel.setLayout(null);

                cardPanel.setPreferredSize(
                        new Dimension(450,240)
                );

                cardPanel.setBackground(
                        new Color(35,75,155)
                );

                cardPanel.setBorder(
                        BorderFactory.createLineBorder(
                                new Color(15,45,95),
                                4
                        )
                );

                // =========================
                // BANK NAME
                // =========================

                JLabel bankLabel =
                        new JLabel(
                                "BS BANK"
                        );

                bankLabel.setBounds(
                        25,
                        20,
                        200,
                        30
                );

                bankLabel.setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                28
                        )
                );

                bankLabel.setForeground(
                        Color.WHITE
                );

                cardPanel.add(bankLabel);

                // =========================
                // CARD TYPE
                // =========================

                JLabel typeLabel =
                        new JLabel(
                                rs.getString("card_type")
                                        .toUpperCase()
                        );

                typeLabel.setBounds(
                        25,
                        65,
                        250,
                        25
                );

                typeLabel.setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                20
                        )
                );

                typeLabel.setForeground(
                        new Color(220,235,255)
                );

                cardPanel.add(typeLabel);

                // =========================
                // CARD NUMBER
                // =========================

                JLabel numberLabel =
                        new JLabel(
                                rs.getString("card_number")
                        );

                numberLabel.setBounds(
                        25,
                        120,
                        320,
                        35
                );

                numberLabel.setFont(
                        new Font(
                                "Consolas",
                                Font.BOLD,
                                26
                        )
                );

                numberLabel.setForeground(
                        Color.WHITE
                );

                cardPanel.add(numberLabel);

                // =========================
                // EXPIRY
                // =========================

                JLabel expiryLabel =
                        new JLabel(
                                "EXP : "
                                        +
                                        rs.getString("expiry_date")
                        );

                expiryLabel.setBounds(
                        25,
                        180,
                        160,
                        25
                );

                expiryLabel.setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                15
                        )
                );

                expiryLabel.setForeground(
                        Color.WHITE
                );

                cardPanel.add(expiryLabel);

                // =========================
                // STATUS
                // =========================

                JLabel statusLabel =
                        new JLabel(
                                rs.getString("status")
                                        .toUpperCase()
                        );

                statusLabel.setBounds(
                        310,
                        175,
                        110,
                        32
                );

                statusLabel.setHorizontalAlignment(
                        SwingConstants.CENTER
                );

                statusLabel.setOpaque(true);

                statusLabel.setBackground(
                        new Color(140,235,150)
                );

                statusLabel.setForeground(
                        new Color(0,70,20)
                );

                statusLabel.setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                14
                        )
                );

                cardPanel.add(statusLabel);

                // =========================
                // LOGO
                // =========================

                ImageIcon imageIcon =
                        new ImageIcon(
                                "src/images/logo2.png"
                        );

                Image image =
                        imageIcon.getImage().getScaledInstance(
                                70,
                                70,
                                Image.SCALE_SMOOTH
                        );

                imageIcon =
                        new ImageIcon(image);

                JLabel logoLabel =
                        new JLabel(imageIcon);

                logoLabel.setBounds(
                        340,
                        15,
                        70,
                        70
                );

                cardPanel.add(logoLabel);

                // =========================
                // ADD CARD PANEL
                // =========================

                cardsPanel.add(cardPanel);
            }

            // =========================
            // NO CARDS
            // =========================

            if (!found) {

                JLabel noCards =
                        new JLabel(
                                "NO CARDS FOUND"
                        );

                noCards.setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                34
                        )
                );

                noCards.setForeground(
                        new Color(20,55,120)
                );

                cardsPanel.add(noCards);
            }

            conn.close();

            cardsPanel.revalidate();

            cardsPanel.repaint();

        }

        catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
}