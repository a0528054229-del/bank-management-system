package GUI2;

import database1.DatabaseConnection;
import database1.PersonService;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginForm extends JFrame {

    // =========================================
    // COMPONENTS
    // =========================================

    JLabel titleLabel;
    JLabel usernameLabel;
    JLabel passwordLabel;
    JLabel logoLabel;

    JTextField usernameField;
    JPasswordField passwordField;

    JButton loginButton;
    JButton createAccountButton;
    JButton forgotPasswordButton;
    JButton exitButton;

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public LoginForm() {

        // =========================================
        // FRAME
        // =========================================

        setTitle("BS BANK LOGIN");

        setSize(1100, 750); // Adjust the size for better presentation

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(12, 30, 70)); // Dark Blue background

        // =========================================
        // LEFT PANEL BACKGROUND (Gradient)
        // =========================================
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBounds(0, 0, 500, 750);
        leftPanel.setBackground(new Color(15, 45, 120));
        add(leftPanel);

        // =========================================
        // RIGHT PANEL BACKGROUND (Gradient)
        // =========================================
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBounds(500, 0, 600, 750);
        rightPanel.setBackground(new Color(0, 20, 60));
        add(rightPanel);

        // =========================================
        // TITLE
        // =========================================
        titleLabel = new JLabel("WELCOME TO BS BANK", SwingConstants.CENTER);
        titleLabel.setBounds(0, 30, 500, 50);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        leftPanel.add(titleLabel);

        // =========================================
        // USERNAME LABEL AND FIELD
        // =========================================
        usernameLabel = new JLabel("Username", SwingConstants.LEFT);
        usernameLabel.setBounds(120, 200, 180, 30);
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        usernameLabel.setForeground(Color.WHITE);
        leftPanel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(120, 230, 300, 40);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        usernameField.setBackground(new Color(30, 40, 60));
        usernameField.setForeground(Color.WHITE);
        leftPanel.add(usernameField);

        // =========================================
        // PASSWORD LABEL AND FIELD
        // =========================================
        passwordLabel = new JLabel("Password", SwingConstants.LEFT);
        passwordLabel.setBounds(120, 300, 180, 30);
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        passwordLabel.setForeground(Color.WHITE);
        leftPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(120, 330, 300, 40);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        passwordField.setBackground(new Color(30, 40, 60));
        passwordField.setForeground(Color.WHITE);
        leftPanel.add(passwordField);

        // =========================================
        // LOGIN BUTTON
        // =========================================
        loginButton = new JButton("LOGIN");
        loginButton.setBounds(120, 400, 300, 50);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        loginButton.setBackground(new Color(0, 110, 255));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 230), 2));
        leftPanel.add(loginButton);

        // =========================================
        // CREATE ACCOUNT BUTTON
        // =========================================
        createAccountButton = new JButton("CREATE ACCOUNT");
        createAccountButton.setBounds(120, 470, 300, 50);
        createAccountButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        createAccountButton.setBackground(new Color(0, 130, 255));
        createAccountButton.setForeground(Color.WHITE);
        createAccountButton.setFocusPainted(false);
        createAccountButton.setBorder(BorderFactory.createLineBorder(new Color(0, 110, 230), 2));
        leftPanel.add(createAccountButton);

        // =========================================
        // FORGOT PASSWORD BUTTON
        // =========================================
        forgotPasswordButton = new JButton("FORGOT PASSWORD");
        forgotPasswordButton.setBounds(120, 540, 300, 50);
        forgotPasswordButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        forgotPasswordButton.setBackground(new Color(0, 130, 255));
        forgotPasswordButton.setForeground(Color.WHITE);
        forgotPasswordButton.setFocusPainted(false);
        forgotPasswordButton.setBorder(BorderFactory.createLineBorder(new Color(0, 110, 230), 2));
        leftPanel.add(forgotPasswordButton);

        // =========================================
        // EXIT BUTTON
        // =========================================
        exitButton = new JButton("EXIT");
        exitButton.setBounds(120, 610, 300, 50);
        exitButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        exitButton.setBackground(new Color(230, 50, 50));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        exitButton.setBorder(BorderFactory.createLineBorder(new Color(200, 20, 20), 2));
        leftPanel.add(exitButton);

        // =========================================
        // IMAGE
        // =========================================
        ImageIcon imageIcon = new ImageIcon("src/images/logo7.png");
        Image image = imageIcon.getImage().getScaledInstance(600, 750, Image.SCALE_SMOOTH);  // Adjust size as needed
        imageIcon = new ImageIcon(image);

        logoLabel = new JLabel(imageIcon);
        logoLabel.setBounds(0, 0, 600, 750);  // Adjust positioning within the panel
        rightPanel.add(logoLabel);

        // =========================================
        // LOGIN ACTION
        // =========================================
        loginButton.addActionListener(e -> {

            try {

                String username = usernameField.getText();

                String password = String.valueOf(passwordField.getPassword());

                String role = PersonService.login(username, password);

                // WRONG LOGIN
                if (role == null) {
                    JOptionPane.showMessageDialog(null, "Wrong Username Or Password");
                    return;
                }

                // USER ROLE
                if (role.equals("user")) {
                    int personId = PersonService.getPersonId(username);
                    dispose();
                    new UserDashboard(username, personId).setVisible(true);
                }

                // EMPLOYEE ROLE
                else if (role.equals("employee")) {
                    String code = JOptionPane.showInputDialog(null, "Enter Employee Code");

                    if (code != null && code.equals("9898")) {
                        int personId = PersonService.getPersonId(username);
                        Connection conn = DatabaseConnection.connect();
                        String sql = "SELECT employee_id FROM employee WHERE person_id=?";
                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setInt(1, personId);
                        ResultSet rs = ps.executeQuery();
                        if (rs.next()) {
                            int employeeId = rs.getInt("employee_id");
                            dispose();
                            new EmployeeDashboard(employeeId).setVisible(true);
                        } else {
                            JOptionPane.showMessageDialog(null, "Employee Not Found");
                        }
                        conn.close();
                    } else {
                        JOptionPane.showMessageDialog(null, "Wrong Employee Code");
                    }
                }

                // MANAGER ROLE
                else if (role.equals("manager")) {
                    String code = JOptionPane.showInputDialog(null, "Enter Manager Code");
                    if (code != null && code.equals("7878")) {
                        dispose();
                        new ManagerDashboard().setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Wrong Manager Code");
                    }
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        // EXIT ACTION
        exitButton.addActionListener(e -> System.exit(0));

        // CREATE ACCOUNT ACTION
        createAccountButton.addActionListener(e -> {
            dispose();
            new CreateAccountForm().setVisible(true);
        });

        // FORGOT PASSWORD ACTION
        forgotPasswordButton.addActionListener(e -> {
            dispose();
            new ForgotPasswordForm().setVisible(true);
        });

        // SHOW
        setVisible(true);
    }
}