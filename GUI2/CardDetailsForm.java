package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CardDetailsForm extends JFrame {

    // =====================================
    // COMPONENTS
    // =====================================

    JTextField cardIdField;

    JLabel cardNumberLabel;
    JLabel cardTypeLabel;
    JLabel cardNameLabel;
    JLabel cardLimitLabel;
    JLabel cardStatusLabel;
    JLabel issueDateLabel;
    JLabel expiryDateLabel;
    JLabel cvvLabel;
    JLabel accountIdLabel;

    JButton searchButton;
    JButton backButton;

    // =====================================
    // CONSTRUCTOR
    // =====================================

    public CardDetailsForm(int userId) {

        // =====================================
        // FRAME
        // =====================================

        setTitle("Card Details");

        setSize(1400,850);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(
                new Color(235,240,252)
        );

        // =====================================
        // LEFT PANEL
        // =====================================

        JPanel leftPanel =
                new JPanel();

        leftPanel.setLayout(null);

        leftPanel.setBounds(
                0,
                0,
                420,
                850
        );

        leftPanel.setBackground(
                new Color(20,45,110)
        );

        add(leftPanel);

        // =====================================
        // TITLES
        // =====================================

        JLabel title1 =
                new JLabel(
                        "CARD",
                        SwingConstants.CENTER
                );

        title1.setBounds(
                30,
                90,
                340,
                60
        );

        title1.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        48
                )
        );

        title1.setForeground(
                Color.WHITE
        );

        leftPanel.add(title1);

        JLabel title2 =
                new JLabel(
                        "DETAILS",
                        SwingConstants.CENTER
                );

        title2.setBounds(
                30,
                155,
                340,
                60
        );

        title2.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        48
                )
        );

        title2.setForeground(
                new Color(120,180,255)
        );

        leftPanel.add(title2);

        // =====================================
        // IMAGE
        // =====================================

        ImageIcon logoIcon =
                new ImageIcon(
                        "src/images/logo4.png"
                );

        Image logoImage =
                logoIcon.getImage().getScaledInstance(
                        220,
                        220,
                        Image.SCALE_SMOOTH
                );

        logoIcon =
                new ImageIcon(logoImage);

        JLabel logoLabel =
                new JLabel(logoIcon);

        logoLabel.setBounds(
                100,
                280,
                220,
                220
        );

        leftPanel.add(logoLabel);

        // =====================================
        // DESCRIPTION
        // =====================================

        JLabel descLabel =
                new JLabel(
                        "<html><center>View full card information<br>connected directly<br>to your database.</center></html>",
                        SwingConstants.CENTER
                );

        descLabel.setBounds(
                40,
                580,
                320,
                100
        );

        descLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        20
                )
        );

        descLabel.setForeground(
                new Color(220,230,255)
        );

        leftPanel.add(descLabel);

        // =====================================
        // RIGHT PANEL
        // =====================================

        JPanel mainPanel =
                new JPanel();

        mainPanel.setLayout(null);

        mainPanel.setBounds(
                470,
                40,
                860,
                720
        );

        mainPanel.setBackground(
                Color.WHITE
        );

        mainPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(180,190,220),
                        3
                )
        );

        add(mainPanel);

        // =====================================
        // TITLE
        // =====================================

        JLabel sectionTitle =
                new JLabel(
                        "Card Information"
                );

        sectionTitle.setBounds(
                40,
                30,
                400,
                40
        );

        sectionTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        32
                )
        );

        sectionTitle.setForeground(
                new Color(20,45,110)
        );

        mainPanel.add(sectionTitle);

        // =====================================
        // CARD ID
        // =====================================

        JLabel cardIdLabel =
                new JLabel("Card ID");

        cardIdLabel.setBounds(
                50,
                110,
                150,
                35
        );

        cardIdLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        cardIdLabel.setForeground(
                new Color(20,45,110)
        );

        mainPanel.add(cardIdLabel);

        // =====================================
        // FIELD
        // =====================================

        cardIdField =
                new JTextField();

        cardIdField.setBounds(
                190,
                110,
                250,
                42
        );

        cardIdField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        cardIdField.setBorder(
                BorderFactory.createLineBorder(
                        new Color(120,150,220),
                        2
                )
        );

        mainPanel.add(cardIdField);

        // =====================================
        // SEARCH BUTTON
        // =====================================

        searchButton =
                new JButton("SEARCH");

        searchButton.setBounds(
                510,
                108,
                180,
                45
        );

        searchButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        searchButton.setBackground(
                new Color(70,120,210)
        );

        searchButton.setForeground(
                Color.WHITE
        );

        searchButton.setFocusPainted(false);

        mainPanel.add(searchButton);

        // =====================================
        // CARD DETAILS PANEL
        // =====================================

        JPanel detailsPanel =
                new JPanel();

        detailsPanel.setLayout(null);

        detailsPanel.setBounds(
                40,
                210,
                760,
                360
        );

        detailsPanel.setBackground(
                new Color(25,50,120)
        );

        detailsPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(15,30,80),
                        4
                )
        );

        mainPanel.add(detailsPanel);

        // =====================================
        // LABELS
        // =====================================

        cardNumberLabel =
                createLabel(
                        "CARD NUMBER : -",
                        40,
                        40
                );

        detailsPanel.add(cardNumberLabel);

        cardTypeLabel =
                createLabel(
                        "CARD TYPE : -",
                        40,
                        85
                );

        detailsPanel.add(cardTypeLabel);

        cardNameLabel =
                createLabel(
                        "CARD NAME : -",
                        40,
                        130
                );

        detailsPanel.add(cardNameLabel);

        cardLimitLabel =
                createLabel(
                        "DAILY LIMIT : -",
                        40,
                        175
                );

        detailsPanel.add(cardLimitLabel);

        cardStatusLabel =
                createLabel(
                        "STATUS : -",
                        40,
                        220
                );

        detailsPanel.add(cardStatusLabel);

        issueDateLabel =
                createLabel(
                        "ISSUE DATE : -",
                        400,
                        40
                );

        detailsPanel.add(issueDateLabel);

        expiryDateLabel =
                createLabel(
                        "EXPIRY DATE : -",
                        400,
                        85
                );

        detailsPanel.add(expiryDateLabel);

        cvvLabel =
                createLabel(
                        "CVV : -",
                        400,
                        130
                );

        detailsPanel.add(cvvLabel);

        accountIdLabel =
                createLabel(
                        "ACCOUNT ID : -",
                        400,
                        175
                );

        detailsPanel.add(accountIdLabel);

        // =====================================
        // BACK BUTTON
        // =====================================

        backButton =
                new JButton("BACK");

        backButton.setBounds(
                310,
                620,
                220,
                55
        );

        backButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        backButton.setBackground(
                new Color(70,120,210)
        );

        backButton.setForeground(
                Color.WHITE
        );

        backButton.setFocusPainted(false);

        mainPanel.add(backButton);

        // =====================================
        // SEARCH ACTION
        // =====================================

        searchButton.addActionListener(e -> {

            try {

                int cardId =
                        Integer.parseInt(
                                cardIdField.getText()
                        );

                Connection conn =
                        DatabaseConnection.connect();

                String sql =

                        "SELECT c.* " +
                                "FROM Card c " +
                                "JOIN Account a " +
                                "ON c.account_id = a.account_id " +
                                "WHERE c.card_id=? " +
                                "AND a.user_id=?";

                PreparedStatement ps =
                        conn.prepareStatement(sql);

                ps.setInt(
                        1,
                        cardId
                );

                ps.setInt(
                        2,
                        userId
                );

                ResultSet rs =
                        ps.executeQuery();

                // =====================================
                // FOUND
                // =====================================

                if (rs.next()) {

                    cardNumberLabel.setText(
                            "CARD NUMBER : " +
                                    rs.getString("card_number")
                    );

                    cardTypeLabel.setText(
                            "CARD TYPE : " +
                                    rs.getString("card_type")
                    );

                    cardNameLabel.setText(
                            "CARD NAME : " +
                                    rs.getString("card_name")
                    );

                    cardLimitLabel.setText(
                            "DAILY LIMIT : " +
                                    rs.getDouble("daily_limit")
                    );

                    cardStatusLabel.setText(
                            "STATUS : " +
                                    rs.getString("status")
                    );

                    issueDateLabel.setText(
                            "ISSUE DATE : " +
                                    rs.getDate("issue_date")
                    );

                    expiryDateLabel.setText(
                            "EXPIRY DATE : " +
                                    rs.getDate("expiry_date")
                    );

                    cvvLabel.setText(
                            "CVV : " +
                                    rs.getString("cvv")
                    );

                    accountIdLabel.setText(
                            "ACCOUNT ID : " +
                                    rs.getInt("account_id")
                    );

                    JOptionPane.showMessageDialog(
                            null,
                            "CARD LOADED SUCCESSFULLY!"
                    );
                }

                else {

                    JOptionPane.showMessageDialog(
                            null,
                            "CARD NOT FOUND!"
                    );
                }

                conn.close();

            }

            catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage()
                );
            }

        });

        // =====================================
        // BACK
        // =====================================

        backButton.addActionListener(e -> {

            dispose();

        });

        // =====================================
        // SHOW
        // =====================================

        setVisible(true);
    }

    // =====================================
    // LABEL STYLE
    // =====================================

    private JLabel createLabel(

            String text,
            int x,
            int y

    ) {

        JLabel label =
                new JLabel(text);

        label.setBounds(
                x,
                y,
                340,
                35
        );

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        label.setForeground(
                Color.WHITE
        );

        return label;
    }
}