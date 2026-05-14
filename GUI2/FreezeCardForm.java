package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FreezeCardForm extends JFrame {

    // =========================
    // COMPONENTS
    // =========================

    JLabel titleLabel;

    JLabel subTitleLabel;

    JLabel cardIdLabel;

    JTextField cardIdField;

    JButton freezeButton;

    JButton activateButton;

    JButton backButton;

    JLabel imageLabel;

    // =========================
    // CONSTRUCTOR
    // =========================

    public FreezeCardForm(int userId) {

        // =========================
        // FRAME
        // =========================

        setTitle("CARD CONTROL");

        setSize(900,600);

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
                new JLabel("CARD CONTROL");

        titleLabel.setBounds(
                250,
                25,
                400,
                50
        );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        38
                )
        );

        titleLabel.setForeground(
                new Color(10,40,90)
        );

        add(titleLabel);

        // =========================
        // SUB TITLE
        // =========================

        subTitleLabel =
                new JLabel(
                        "Freeze or activate your card safely"
                );

        subTitleLabel.setBounds(
                255,
                80,
                400,
                30
        );

        subTitleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        subTitleLabel.setForeground(
                new Color(80,100,150)
        );

        add(subTitleLabel);

        // =========================
        // CARD ID LABEL
        // =========================

        cardIdLabel =
                new JLabel("CARD ID");

        cardIdLabel.setBounds(
                70,
                190,
                180,
                35
        );

        cardIdLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        cardIdLabel.setForeground(
                new Color(10,40,90)
        );

        add(cardIdLabel);

        // =========================
        // CARD ID FIELD
        // =========================

        cardIdField =
                new JTextField();

        cardIdField.setBounds(
                230,
                190,
                280,
                42
        );

        cardIdField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        add(cardIdField);

        // =========================
        // IMAGE
        // =========================

        ImageIcon icon =
                new ImageIcon(
                        "src/images/logo4.png"
                );

        Image image =
                icon.getImage().getScaledInstance(
                        280,
                        280,
                        Image.SCALE_SMOOTH
                );

        icon =
                new ImageIcon(image);

        imageLabel =
                new JLabel(icon);

        imageLabel.setBounds(
                560,
                140,
                280,
                280
        );

        add(imageLabel);

        // =========================
        // FREEZE BUTTON
        // =========================

        freezeButton =
                new JButton("FREEZE CARD");

        freezeButton.setBounds(
                90,
                320,
                260,
                55
        );

        freezeButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        freezeButton.setBackground(
                new Color(190,70,70)
        );

        freezeButton.setForeground(
                Color.WHITE
        );

        freezeButton.setFocusPainted(false);

        add(freezeButton);

        // =========================
        // ACTIVATE BUTTON
        // =========================

        activateButton =
                new JButton("ACTIVATE CARD");

        activateButton.setBounds(
                90,
                400,
                260,
                55
        );

        activateButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        activateButton.setBackground(
                new Color(60,140,90)
        );

        activateButton.setForeground(
                Color.WHITE
        );

        activateButton.setFocusPainted(false);

        add(activateButton);

        // =========================
        // BACK BUTTON
        // =========================

        backButton =
                new JButton("BACK");

        backButton.setBounds(
                360,
                500,
                180,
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
        // FREEZE ACTION
        // =========================

        freezeButton.addActionListener(e -> {

            updateCardStatus(
                    userId,
                    "blocked"
            );

        });

        // =========================
        // ACTIVATE ACTION
        // =========================

        activateButton.addActionListener(e -> {

            updateCardStatus(
                    userId,
                    "active"
            );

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
    // UPDATE STATUS
    // =========================

    private void updateCardStatus(
            int userId,
            String status
    ) {

        try {

            // =========================
            // GET CARD ID
            // =========================

            String text =
                    cardIdField.getText()
                            .replace(",", "")
                            .trim();

            if (text.isEmpty()) {

                JOptionPane.showMessageDialog(
                        null,
                        "ENTER CARD ID!"
                );

                return;
            }

            int cardId =
                    Integer.parseInt(text);

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // CHECK CARD
            // =========================

            String checkSql =
                    "SELECT c.card_id " +
                            "FROM Card c " +
                            "JOIN Account a " +
                            "ON c.account_id = a.account_id " +
                            "WHERE c.card_id = ? " +
                            "AND a.user_id = ?";

            PreparedStatement checkPs =
                    conn.prepareStatement(checkSql);

            checkPs.setInt(1, cardId);

            checkPs.setInt(2, userId);

            ResultSet rs =
                    checkPs.executeQuery();

            if (!rs.next()) {

                JOptionPane.showMessageDialog(
                        null,
                        "CARD NOT FOUND!"
                );

                conn.close();

                return;
            }

            // =========================
            // CONFIRM
            // =========================

            int confirm =
                    JOptionPane.showConfirmDialog(
                            null,
                            "ARE YOU SURE ?",
                            "CONFIRM",
                            JOptionPane.YES_NO_OPTION
                    );

            if (confirm != JOptionPane.YES_OPTION) {

                conn.close();

                return;
            }

            // =========================
            // UPDATE
            // =========================

            String sql =
                    "UPDATE Card " +
                            "SET status = ? " +
                            "WHERE card_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, status);

            ps.setInt(2, cardId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                if (status.equals("blocked")) {

                    JOptionPane.showMessageDialog(
                            null,
                            "CARD FROZEN SUCCESSFULLY!"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "CARD ACTIVATED SUCCESSFULLY!"
                    );
                }

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "UPDATE FAILED!"
                );
            }

            conn.close();

            cardIdField.setText("");

        }

        catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "CARD ID MUST BE NUMBER!"
            );
        }

        catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    ex.getMessage()
            );
        }
    }
}