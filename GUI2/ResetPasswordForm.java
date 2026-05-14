package GUI2;

import database1.DatabaseConnection;
import database1.PersonService;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ResetPasswordForm extends JFrame {

    // =========================
    // COMPONENTS
    // =========================

    JLabel titleLabel;
    JLabel passwordLabel;
    JPasswordField passwordField;
    JButton resetButton;
    String email;

    // =========================
    // CONSTRUCTOR
    // =========================

    public ResetPasswordForm(String email) {
        this.email = email;

        setTitle("Reset Password");
        setSize(550, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 245, 245));

        // =========================
        // TITLE
        // =========================
        titleLabel = new JLabel("CREATE NEW PASSWORD", SwingConstants.CENTER);
        titleLabel.setBounds(100, 30, 350, 40);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(50, 100, 200));
        add(titleLabel);

        // =========================
        // PASSWORD FIELD
        // =========================
        passwordLabel = new JLabel("New Password");
        passwordLabel.setBounds(50, 120, 150, 30);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 18));
        passwordLabel.setForeground(new Color(50, 50, 100));
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(200, 120, 250, 35);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordField.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2));
        add(passwordField);

        // =========================
        // RESET BUTTON
        // =========================
        resetButton = new JButton("RESET PASSWORD");
        resetButton.setBounds(150, 200, 250, 40);
        resetButton.setFont(new Font("Arial", Font.BOLD, 18));
        resetButton.setBackground(new Color(70, 130, 180));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFocusPainted(false);
        resetButton.setBorder(BorderFactory.createLineBorder(new Color(50, 100, 200), 2));
        add(resetButton);

        // =========================
        // RESET ACTION
        // =========================
        resetButton.addActionListener(e -> {
            String newPassword = String.valueOf(passwordField.getPassword());

            if (newPassword.length() < 6) {
                JOptionPane.showMessageDialog(null, "Password must be at least 6 characters.");
                return;
            }

            PersonService.updatePasswordByEmail(email, newPassword);

            JOptionPane.showMessageDialog(null, "Password Updated Successfully");

            dispose();
            new LoginForm().setVisible(true);
        });

        // =========================
        // BACK BUTTON
        // =========================
        JButton backButton = new JButton("BACK");
        backButton.setBounds(150, 270, 250, 40);
        backButton.setFont(new Font("Arial", Font.BOLD, 18));
        backButton.setBackground(new Color(150, 150, 150));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 2));
        add(backButton);

        backButton.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });
    }

    // =========================
    // MAIN METHOD
    // =========================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ResetPasswordForm("user@example.com").setVisible(true));
    }
}