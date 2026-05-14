package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PersonService {

    // =========================
    // CREATE PERSON
    // =========================

    public static boolean createPerson(
            int personId,
            String firstName,
            String lastName,
            String email,
            String username,
            String password,
            String city,
            String street,
            String buildingNumber,
            String role
    ) {

        try {

            if (
                    ValidationService.isEmptyField(firstName)
                            ||
                            ValidationService.isEmptyField(lastName)
                            ||
                            ValidationService.isEmptyField(email)
                            ||
                            ValidationService.isEmptyField(username)
                            ||
                            ValidationService.isEmptyField(password)
            ) {

                return false;
            }

            if (
                    !ValidationService.isValidEmail(email)
            ) {

                return false;
            }

            if (
                    !ValidationService.isStrongPassword(password)
            ) {

                return false;
            }

            if (
                    !ValidationService.isValidUsername(username)
            ) {

                return false;
            }

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // CHECK USERNAME OR EMAIL
            // =========================

            String checkSql =
                    "SELECT * FROM Person " +
                            "WHERE email = ? " +
                            "OR username = ?";

            PreparedStatement checkPs =
                    conn.prepareStatement(checkSql);

            checkPs.setString(1, email);

            checkPs.setString(2, username);

            ResultSet checkRs =
                    checkPs.executeQuery();

            if (checkRs.next()) {

                return false;
            }

            // =========================
            // INSERT PERSON
            // =========================

            String sql =
                    "INSERT INTO Person VALUES " +
                            "(?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, personId);

            ps.setString(2, firstName);

            ps.setString(3, lastName);

            ps.setString(4, email);

            ps.setString(5, username);

            ps.setString(6, password);

            ps.setString(7, city);

            ps.setString(8, street);

            ps.setString(9, buildingNumber);

            ps.setString(10, role);

            int rows =
                    ps.executeUpdate();

            return rows > 0;

        }

        catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // LOGIN
    // =========================

    public static String login(
            String username,
            String password
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT role FROM Person " +
                            "WHERE username = ? " +
                            "AND password = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, username);

            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                return rs.getString("role");
            }

        }

        catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    // =========================
    // CHECK EMAIL EXISTS
    // =========================

    public static boolean emailExists(
            String email
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM Person " +
                            "WHERE email = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, email);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        }

        catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // UPDATE PASSWORD BY EMAIL
    // =========================

    public static void updatePasswordByEmail(
            String email,
            String newPassword
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE Person " +
                            "SET password = ? " +
                            "WHERE email = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newPassword);

            ps.setString(2, email);

            ps.executeUpdate();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }
    public static int getPersonId(String username) {

        int id = -1;

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT person_id FROM Person " +
                            "WHERE username = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, username);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                id =
                        rs.getInt("person_id");
            }

        }

        catch (Exception e) {

            e.printStackTrace();
        }

        return id;
    }
}