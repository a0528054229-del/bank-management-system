package GUI2;

import database1.DatabaseConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ForgotPasswordForm extends JFrame {

    JLabel titleLabel;
    JLabel emailLabel;
    JTextField emailField;
    JButton sendButton;
    JButton backButton;

    // =========================
    // CONSTRUCTOR
    // =========================
    public ForgotPasswordForm() {

        // =========================
        // FRAME SETUP
        // =========================
        setTitle("Forgot Password");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 255, 255));

        // =========================
        // BACKGROUND IMAGE
        // =========================
        ImageIcon backgroundIcon = new ImageIcon("src/images/background.png");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(650, 450, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, 650, 450);
        add(backgroundLabel);

        // =========================
        // TITLE
        // =========================
        titleLabel = new JLabel("RESET YOUR PASSWORD");
        titleLabel.setBounds(150, 40, 350, 50);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(20, 50, 100));
        backgroundLabel.add(titleLabel);

        // =========================
        // EMAIL LABEL AND FIELD
        // =========================
        emailLabel = new JLabel("Enter Your Email");
        emailLabel.setBounds(50, 150, 200, 30);
        emailLabel.setFont(new Font("Arial", Font.BOLD, 18));
        emailLabel.setForeground(new Color(20, 50, 100));
        backgroundLabel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(250, 150, 300, 30);
        emailField.setFont(new Font("Arial", Font.PLAIN, 16));
        emailField.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2));
        backgroundLabel.add(emailField);

        // =========================
        // SEND BUTTON
        // =========================
        sendButton = new JButton("Verify Email");
        sendButton.setBounds(150, 220, 350, 45);
        sendButton.setFont(new Font("Arial", Font.BOLD, 18));
        sendButton.setBackground(new Color(70, 130, 180));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        sendButton.setBorder(BorderFactory.createLineBorder(new Color(50, 90, 150), 2));
        backgroundLabel.add(sendButton);

        // =========================
        // BACK BUTTON
        // =========================
        backButton = new JButton("Back");
        backButton.setBounds(150, 280, 350, 45);
        backButton.setFont(new Font("Arial", Font.BOLD, 18));
        backButton.setBackground(new Color(150, 150, 150));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 2));
        backgroundLabel.add(backButton);

        // =========================
        // BUTTON ACTION LISTENER
        // =========================
        sendButton.addActionListener(e -> {
            String email = emailField.getText().trim();
            if (email.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please Enter Your Email!");
                return;
            }

            try {
                Connection conn = DatabaseConnection.connect();
                String sql = "SELECT * FROM Person WHERE email = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, email);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Email Verified Successfully");
                    new ResetPasswordForm(email).setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Email Does Not Exist");
                }
                conn.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

        // =========================
        // SHOW FRAME
        // =========================
        setVisible(true);
    }

    // =========================
    // MAIN METHOD
    // =========================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ForgotPasswordForm::new);
    }
}