package GUI2;

import database1.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class EditUserProfileForm extends JFrame {

    JLabel titleLabel;
    JLabel usernameLabel;
    JLabel emailLabel;
    JLabel passwordLabel;
    JLabel cityLabel;
    JLabel streetLabel;
    JLabel buildingLabel;

    JTextField usernameField;
    JTextField emailField;
    JTextField streetField;
    JTextField buildingField;

    JPasswordField passwordField;

    JComboBox<String> cityBox;

    JButton updateButton;
    JButton backButton;

    int userId;

    String[] allowedCities = {
            "Nablus",
            "Ramallah",
            "Jenin",
            "Hebron",
            "Bethlehem",
            "Tulkarm",
            "Qalqilya",
            "Jericho",
            "Salfit",
            "Tubas"
    };

    public EditUserProfileForm(int userId) {

        this.userId = userId;

        setTitle("Edit Profile");
        setSize(700, 620);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(235, 242, 255));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBounds(45, 35, 590, 500);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createLineBorder(new Color(120, 150, 220), 3));
        add(mainPanel);

        titleLabel = new JLabel("EDIT YOUR PROFILE", SwingConstants.CENTER);
        titleLabel.setBounds(90, 25, 400, 45);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleLabel.setForeground(new Color(20, 50, 100));
        mainPanel.add(titleLabel);

        usernameLabel = createLabel("Username", 55, 100);
        mainPanel.add(usernameLabel);

        usernameField = createTextField(210, 100);
        mainPanel.add(usernameField);

        emailLabel = createLabel("Email", 55, 155);
        mainPanel.add(emailLabel);

        emailField = createTextField(210, 155);
        mainPanel.add(emailField);

        passwordLabel = createLabel("Password", 55, 210);
        mainPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(210, 210, 310, 38);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passwordField.setBorder(BorderFactory.createLineBorder(new Color(130, 160, 220), 2));
        mainPanel.add(passwordField);

        cityLabel = createLabel("City", 55, 265);
        mainPanel.add(cityLabel);

        cityBox = new JComboBox<>(allowedCities);
        cityBox.setBounds(210, 265, 310, 38);
        cityBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        cityBox.setBackground(Color.WHITE);
        mainPanel.add(cityBox);

        streetLabel = createLabel("Street", 55, 320);
        mainPanel.add(streetLabel);

        streetField = createTextField(210, 320);
        mainPanel.add(streetField);

        buildingLabel = createLabel("Building No.", 55, 375);
        mainPanel.add(buildingLabel);

        buildingField = createTextField(210, 375);
        mainPanel.add(buildingField);

        updateButton = createButton("UPDATE", 120, 440, new Color(70, 130, 200));
        mainPanel.add(updateButton);

        backButton = createButton("BACK", 320, 440, new Color(20, 50, 100));
        mainPanel.add(backButton);

        loadUserData();

        updateButton.addActionListener(e -> updateProfile());

        backButton.addActionListener(e -> {
            dispose();
        });

        setVisible(true);
    }

    private void loadUserData() {

        try {

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "SELECT username, email, city, street, building_number " +
                            "FROM Person WHERE person_id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                usernameField.setText(rs.getString("username"));
                emailField.setText(rs.getString("email"));
                streetField.setText(rs.getString("street"));
                buildingField.setText(rs.getString("building_number"));

                String city = rs.getString("city");

                if (city != null) {
                    cityBox.setSelectedItem(city);
                }
            }

            conn.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading user data: " + e.getMessage()
            );
        }
    }

    private void updateProfile() {

        String newUsername = usernameField.getText().trim();
        String newEmail = emailField.getText().trim();
        String newPassword = String.valueOf(passwordField.getPassword()).trim();
        String newCity = cityBox.getSelectedItem().toString();
        String newStreet = streetField.getText().trim();
        String newBuilding = buildingField.getText().trim();

        if (
                newUsername.isEmpty()
                        ||
                        newEmail.isEmpty()
                        ||
                        newPassword.isEmpty()
                        ||
                        newStreet.isEmpty()
                        ||
                        newBuilding.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields."
            );

            return;
        }

        if (!newEmail.contains("@") || !newEmail.contains(".")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid email format."
            );

            return;
        }

        if (newPassword.length() < 6) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password must be at least 6 characters."
            );

            return;
        }

        try {

            Connection conn = DatabaseConnection.connect();

            String sql =
                    "UPDATE Person SET " +
                            "username = ?, " +
                            "email = ?, " +
                            "password = ?, " +
                            "city = ?, " +
                            "street = ?, " +
                            "building_number = ? " +
                            "WHERE person_id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, newUsername);
            ps.setString(2, newEmail);
            ps.setString(3, newPassword);
            ps.setString(4, newCity);
            ps.setString(5, newStreet);
            ps.setString(6, newBuilding);
            ps.setInt(7, userId);

            int rows = ps.executeUpdate();

            conn.close();

            if (rows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Profile updated successfully."
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Profile update failed."
                );
            }

        } catch (SQLIntegrityConstraintViolationException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username or email already exists."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error updating profile: " + e.getMessage()
            );
        }
    }

    private JLabel createLabel(String text, int x, int y) {

        JLabel label = new JLabel(text);

        label.setBounds(x, y, 150, 35);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(new Color(20, 50, 100));

        return label;
    }

    private JTextField createTextField(int x, int y) {

        JTextField field = new JTextField();

        field.setBounds(x, y, 310, 38);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createLineBorder(new Color(130, 160, 220), 2));

        return field;
    }

    private JButton createButton(String text, int x, int y, Color color) {

        JButton button = new JButton(text);

        button.setBounds(x, y, 160, 45);
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        return button;
    }
}