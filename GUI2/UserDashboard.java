package GUI2;

import javax.swing.*;
import java.awt.*;

public class UserDashboard extends JFrame {

    JLabel welcomeLabel;
    JLabel subtitleLabel;

    JPanel menuPanel;
    JPanel contentPanel;

    JButton accountsButton;
    JButton transactionsButton;
    JButton historyButton;
    JButton cardsButton;
    JButton logoutButton;

    public UserDashboard(String username, int userId) {

        setTitle("BS BANK - USER DASHBOARD");
        setSize(1300, 800);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(225, 235, 250));

        welcomeLabel = new JLabel("WELCOME " + username.toUpperCase());
        welcomeLabel.setBounds(350, 25, 600, 45);
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        welcomeLabel.setForeground(new Color(10, 40, 90));
        add(welcomeLabel);

        subtitleLabel = new JLabel("BS BANK USER DASHBOARD");
        subtitleLabel.setBounds(420, 75, 450, 30);
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        subtitleLabel.setForeground(new Color(60, 90, 140));
        add(subtitleLabel);

        menuPanel = new JPanel();
        menuPanel.setLayout(null);
        menuPanel.setBounds(40, 135, 330, 570);
        menuPanel.setBackground(new Color(18, 45, 105));
        menuPanel.setBorder(BorderFactory.createLineBorder(new Color(18, 45, 105), 4));
        add(menuPanel);

        accountsButton = createMenuButton("👤", "EDIT ACCOUNT", 30);
        transactionsButton = createMenuButton("💱", "TRANSACTIONS", 135);
        historyButton = createMenuButton("📋", "TRANSACTION HISTORY", 240);
        cardsButton = createMenuButton("💳", "CARDS", 345);
        logoutButton = createMenuButton("↪", "LOGOUT", 450);

        menuPanel.add(accountsButton);
        menuPanel.add(transactionsButton);
        menuPanel.add(historyButton);
        menuPanel.add(cardsButton);
        menuPanel.add(logoutButton);

        contentPanel = new JPanel();
        contentPanel.setLayout(null);
        contentPanel.setBounds(410, 135, 830, 570);
        contentPanel.setBackground(new Color(10, 45, 95));
        contentPanel.setBorder(BorderFactory.createLineBorder(new Color(180, 200, 230), 2));
        add(contentPanel);

        ImageIcon imageIcon = new ImageIcon("src/images/logo.png");
        Image image = imageIcon.getImage().getScaledInstance(830, 570, Image.SCALE_SMOOTH);
        imageIcon = new ImageIcon(image);

        JLabel imageLabel = new JLabel(imageIcon);
        imageLabel.setBounds(0, 0, 830, 570);
        contentPanel.add(imageLabel);

        accountsButton.addActionListener(e -> {
            new EditUserProfileForm(userId);
        });

        transactionsButton.addActionListener(e -> {
            new TransactionForm(userId);
        });

        historyButton.addActionListener(e -> {
            new TransactionHistoryForm(userId);
        });

        cardsButton.addActionListener(e -> {
            new CardMenuForm(userId);
        });

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

        setVisible(true);
    }

    private JButton createMenuButton(String icon, String text, int y) {

        JButton button = new JButton(icon + "   " + text);

        button.setBounds(25, y, 280, 85);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Segoe UI Emoji", Font.BOLD, 20));
        button.setBackground(new Color(70, 115, 185));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(20, 45, 90), 3));

        return button;
    }
}