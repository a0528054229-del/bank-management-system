package GUI2;

import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {

    JLabel titleLabel;

    JLabel subTitleLabel;

    JLabel imageLabel;

    JLabel loadingLabel;

    JLabel footerLabel;

    JProgressBar progressBar;

    JPanel mainCard;

    public SplashScreen() {

        // =========================================
        // FRAME
        // =========================================

        setTitle("BS BANK");

        setSize(1400,850);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        getContentPane().setBackground(
                new Color(5,18,55)
        );

        // =========================================
        // BACKGROUND DESIGN
        // =========================================

        JPanel leftGlow =
                new JPanel();

        leftGlow.setBounds(
                -150,
                -100,
                500,
                400
        );

        leftGlow.setBackground(
                new Color(0,90,255,70)
        );

        add(leftGlow);

        JPanel rightGlow =
                new JPanel();

        rightGlow.setBounds(
                1000,
                500,
                450,
                300
        );

        rightGlow.setBackground(
                new Color(0,120,255,60)
        );

        add(rightGlow);

        // =========================================
        // MAIN CARD
        // =========================================

        mainCard =
                new JPanel();

        mainCard.setLayout(null);

        mainCard.setBounds(
                300,
                55,
                800,
                700
        );

        mainCard.setBackground(
                new Color(12,28,75)
        );

        mainCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(100,160,255),
                                2
                        ),
                        BorderFactory.createEmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );

        add(mainCard);

        // =========================================
        // TOP LINE
        // =========================================

        JPanel topLine =
                new JPanel();

        topLine.setBounds(
                0,
                0,
                800,
                8
        );

        topLine.setBackground(
                new Color(0,140,255)
        );

        mainCard.add(topLine);

        // =========================================
        // TITLE
        // =========================================

        titleLabel =
                new JLabel(
                        "WELCOME TO BS BANK",
                        SwingConstants.CENTER
                );

        titleLabel.setBounds(
                70,
                35,
                650,
                70
        );

        titleLabel.setFont(
                new Font(
                        "Serif",
                        Font.BOLD,
                        54
                )
        );

        titleLabel.setForeground(
                Color.WHITE
        );

        mainCard.add(titleLabel);

        // =========================================
        // SUBTITLE
        // =========================================

        subTitleLabel =
                new JLabel(
                        "SMART • SECURE • DIGITAL BANKING",
                        SwingConstants.CENTER
                );

        subTitleLabel.setBounds(
                170,
                100,
                450,
                35
        );

        subTitleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        subTitleLabel.setForeground(
                new Color(170,210,255)
        );

        mainCard.add(subTitleLabel);

        // =========================================
        // IMAGE
        // =========================================

        ImageIcon imageIcon =
                new ImageIcon(
                        "src/images/logo7.png"
                );

        Image image =
                imageIcon.getImage().getScaledInstance(
                        700,
                        390,
                        Image.SCALE_SMOOTH
                );

        imageIcon =
                new ImageIcon(image);

        imageLabel =
                new JLabel(imageIcon);

        imageLabel.setBounds(
                50,
                160,
                700,
                390
        );

        imageLabel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(180,220,255),
                        2
                )
        );

        mainCard.add(imageLabel);

        // =========================================
        // SHADOW PANEL
        // =========================================

        JPanel shadow =
                new JPanel();

        shadow.setBounds(
                60,
                170,
                700,
                390
        );

        shadow.setBackground(
                new Color(255,255,255,15)
        );

        mainCard.add(shadow);

        mainCard.setComponentZOrder(
                shadow,
                1
        );

        mainCard.setComponentZOrder(
                imageLabel,
                0
        );

        // =========================================
        // LOADING LABEL
        // =========================================

        loadingLabel =
                new JLabel(
                        "Loading Banking System...",
                        SwingConstants.CENTER
                );

        loadingLabel.setBounds(
                180,
                570,
                430,
                40
        );

        loadingLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        32
                )
        );

        loadingLabel.setForeground(
                Color.WHITE
        );

        mainCard.add(loadingLabel);

        // =========================================
        // PROGRESS BAR
        // =========================================

        progressBar =
                new JProgressBar();

        progressBar.setBounds(
                140,
                625,
                520,
                38
        );

        progressBar.setStringPainted(true);

        progressBar.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        progressBar.setForeground(
                new Color(0,150,255)
        );

        progressBar.setBackground(
                new Color(230,235,255)
        );

        progressBar.setBorder(
                BorderFactory.createLineBorder(
                        Color.WHITE,
                        2
                )
        );

        mainCard.add(progressBar);

        // =========================================
        // FOOTER
        // =========================================

        footerLabel =
                new JLabel(
                        "Powered By BS BANK SYSTEM",
                        SwingConstants.CENTER
                );

        footerLabel.setBounds(
                250,
                670,
                300,
                20
        );

        footerLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        footerLabel.setForeground(
                new Color(180,200,255)
        );

        mainCard.add(footerLabel);

        // =========================================
        // SHOW
        // =========================================

        setVisible(true);

        // =========================================
        // LOADING EFFECT
        // =========================================

        new Thread(() -> {

            try {

                for (int i = 0; i <= 100; i++) {

                    progressBar.setValue(i);

                    Thread.sleep(30);
                }

                dispose();

                new LoginForm().setVisible(true);

            }

            catch (Exception e) {

                e.printStackTrace();
            }

        }).start();
    }
}