package GUI2;

import database1.AccountService;
import database1.PersonService;
import database1.UserService;

import javax.swing.*;
import java.awt.*;

public class CreateAccountForm extends JFrame {

    JLabel titleLabel;

    JLabel firstNameLabel;
    JLabel lastNameLabel;
    JLabel emailLabel;
    JLabel usernameLabel;
    JLabel passwordLabel;
    JLabel cityLabel;
    JLabel streetLabel;
    JLabel buildingLabel;

    JTextField firstNameField;
    JTextField lastNameField;
    JTextField emailField;
    JTextField usernameField;
    JTextField streetField;
    JTextField buildingField;

    JPasswordField passwordField;

    JComboBox<String> cityBox;

    JButton createButton;
    JButton backButton;

    JLabel imageLabel;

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

    public CreateAccountForm() {

        setTitle("CREATE ACCOUNT");
        setSize(1150, 780);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(
                new Color(235, 242, 252)
        );

        titleLabel = new JLabel("CREATE NEW ACCOUNT");
        titleLabel.setBounds(310, 25, 500, 45);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(new Color(10, 40, 90));
        add(titleLabel);

        firstNameLabel = createLabel("First Name", 80, 120);
        add(firstNameLabel);

        firstNameField = createField(280, 120);
        add(firstNameField);

        lastNameLabel = createLabel("Last Name", 80, 180);
        add(lastNameLabel);

        lastNameField = createField(280, 180);
        add(lastNameField);

        emailLabel = createLabel("Email", 80, 240);
        add(emailLabel);

        emailField = createField(280, 240);
        add(emailField);

        usernameLabel = createLabel("Username", 80, 300);
        add(usernameLabel);

        usernameField = createField(280, 300);
        add(usernameField);

        passwordLabel = createLabel("Password", 80, 360);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(280, 360, 320, 38);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        add(passwordField);

        cityLabel = createLabel("City", 80, 420);
        add(cityLabel);

        cityBox = new JComboBox<>(allowedCities);
        cityBox.setBounds(280, 420, 320, 38);
        cityBox.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        cityBox.setBackground(Color.WHITE);
        add(cityBox);

        streetLabel = createLabel("Street", 80, 480);
        add(streetLabel);

        streetField = createField(280, 480);
        add(streetField);

        buildingLabel = createLabel("Building No.", 80, 540);
        add(buildingLabel);

        buildingField = createField(280, 540);
        add(buildingField);

        createButton = new JButton("CREATE ACCOUNT");
        createButton.setBounds(150, 650, 220, 48);
        createButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        createButton.setBackground(new Color(55, 95, 180));
        createButton.setForeground(Color.WHITE);
        createButton.setFocusPainted(false);
        add(createButton);

        backButton = new JButton("BACK");
        backButton.setBounds(410, 650, 160, 48);
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        backButton.setBackground(new Color(20, 50, 100));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        add(backButton);

        ImageIcon imageIcon = new ImageIcon("src/images/logo1.png");
        Image image = imageIcon.getImage().getScaledInstance(
                470,
                470,
                Image.SCALE_SMOOTH
        );

        imageIcon = new ImageIcon(image);
        imageLabel = new JLabel(imageIcon);
        imageLabel.setBounds(650, 150, 470, 470);
        add(imageLabel);

        createButton.addActionListener(e -> createAccount());

        backButton.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

        setVisible(true);
    }

    private void createAccount() {

        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String email = emailField.getText().trim();
        String username = usernameField.getText().trim();

        String password =
                String.valueOf(passwordField.getPassword()).trim();

        String city =
                cityBox.getSelectedItem().toString();

        String street = streetField.getText().trim();
        String building = buildingField.getText().trim();

        if (
                firstName.isEmpty()
                        ||
                        lastName.isEmpty()
                        ||
                        email.isEmpty()
                        ||
                        username.isEmpty()
                        ||
                        password.isEmpty()
                        ||
                        street.isEmpty()
                        ||
                        building.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    null,
                    "Please Fill All Fields!"
            );

            return;
        }

        if (!email.contains("@") || !email.contains(".")) {

            JOptionPane.showMessageDialog(
                    null,
                    "Invalid Email!"
            );

            return;
        }

        if (password.length() < 6) {

            JOptionPane.showMessageDialog(
                    null,
                    "Password Must Be At Least 6 Characters!"
            );

            return;
        }

        try {

            int personId =
                    (int) (Math.random() * 100000);

            boolean result =
                    PersonService.createPerson(
                            personId,
                            firstName,
                            lastName,
                            email,
                            username,
                            password,
                            city,
                            street,
                            building,
                            "user"
                    );

            if (result) {

                UserService.createUser(
                        personId,
                        "active",
                        personId
                );

                AccountService.createAccountForUser(
                        personId
                );

                JOptionPane.showMessageDialog(
                        null,
                        "Account Created Successfully!"
                );

                dispose();

                new LoginForm().setVisible(true);

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Username Or Email Already Exists!"
                );
            }

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database Error!"
            );
        }
    }

    private JLabel createLabel(String text, int x, int y) {

        JLabel label = new JLabel(text);

        label.setBounds(x, y, 180, 30);
        label.setFont(new Font("Segoe UI", Font.BOLD, 20));
        label.setForeground(new Color(20, 50, 100));

        return label;
    }

    private JTextField createField(int x, int y) {

        JTextField field = new JTextField();

        field.setBounds(x, y, 320, 38);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 17));

        return field;
    }
}