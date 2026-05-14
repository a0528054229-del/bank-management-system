package GUI2;

import javax.swing.*;
import java.awt.*;

public class CardMenuForm extends JFrame {

    // =========================
    // COMPONENTS
    // =========================

    JLabel titleLabel;

    JLabel subtitleLabel;

    JLabel imageLabel;

    JButton viewCardsButton;

    JButton createCardButton;

    JButton freezeCardButton;

    JButton detailsButton;

    JButton backButton;

    // =========================
    // CONSTRUCTOR
    // =========================

    public CardMenuForm(int userId) {

        // =========================
        // FRAME
        // =========================

        setTitle("BS BANK - CARDS");

        setSize(1100,700);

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
                        "CARD MANAGEMENT"
                );

        titleLabel.setBounds(
                320,
                20,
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
                        "MANAGE ALL YOUR BANK CARDS"
                );

        subtitleLabel.setBounds(
                350,
                70,
                450,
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
        // IMAGE
        // =========================

        ImageIcon imageIcon =
                new ImageIcon(
                        "src/images/logo4.png"
                );

        Image image =
                imageIcon.getImage().getScaledInstance(
                        420,
                        420,
                        Image.SCALE_SMOOTH
                );

        imageIcon =
                new ImageIcon(image);

        imageLabel =
                new JLabel(imageIcon);

        imageLabel.setBounds(
                610,
                150,
                420,
                420
        );

        add(imageLabel);

        // =========================
        // VIEW CARDS BUTTON
        // =========================

        viewCardsButton =
                new JButton(
                        "VIEW CARDS"
                );

        viewCardsButton.setBounds(
                100,
                160,
                320,
                60
        );

        viewCardsButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        viewCardsButton.setBackground(
                new Color(45,85,170)
        );

        viewCardsButton.setForeground(
                Color.WHITE
        );

        viewCardsButton.setFocusPainted(false);

        add(viewCardsButton);

        // =========================
        // CREATE CARD BUTTON
        // =========================

        createCardButton =
                new JButton(
                        "CREATE NEW CARD"
                );

        createCardButton.setBounds(
                100,
                270,
                320,
                60
        );

        createCardButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        createCardButton.setBackground(
                new Color(60,140,90)
        );

        createCardButton.setForeground(
                Color.WHITE
        );

        createCardButton.setFocusPainted(false);

        add(createCardButton);

        // =========================
        // FREEZE CARD BUTTON
        // =========================

        freezeCardButton =
                new JButton(
                        "FREEZE CARD"
                );

        freezeCardButton.setBounds(
                100,
                380,
                320,
                60
        );

        freezeCardButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        freezeCardButton.setBackground(
                new Color(190,70,70)
        );

        freezeCardButton.setForeground(
                Color.WHITE
        );

        freezeCardButton.setFocusPainted(false);

        add(freezeCardButton);

        // =========================
        // CARD DETAILS BUTTON
        // =========================

        detailsButton =
                new JButton(
                        "CARD DETAILS"
                );

        detailsButton.setBounds(
                100,
                490,
                320,
                60
        );

        detailsButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        detailsButton.setBackground(
                new Color(90,90,170)
        );

        detailsButton.setForeground(
                Color.WHITE
        );

        detailsButton.setFocusPainted(false);

        add(detailsButton);

        // =========================
        // BACK BUTTON
        // =========================

        backButton =
                new JButton(
                        "BACK"
                );

        backButton.setBounds(
                430,
                600,
                200,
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

        viewCardsButton.addActionListener(e -> {

            new CardsForm(userId);

        });

       createCardButton.addActionListener(e -> {

            new CreateCardForm(userId);

       });

        freezeCardButton.addActionListener(e -> {

            new FreezeCardForm(userId);

        });

        detailsButton.addActionListener(e -> {

            new CardDetailsForm(userId);

        });

        backButton.addActionListener(e -> {

            dispose();

        });

        // =========================
        // SHOW FRAME
        // =========================

        setVisible(true);
    }
}