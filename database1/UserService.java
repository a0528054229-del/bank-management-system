package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.Random;

public class UserService {

    // =========================
    // CREATE USER
    // =========================

    public static boolean createUser(

            int userId,
            String accountStatus,
            int personId

    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // CHECK PERSON EXISTS
            // =========================

            String checkPersonSql =
                    "SELECT * FROM person " +
                            "WHERE person_id = ?";

            PreparedStatement checkPersonPs =
                    conn.prepareStatement(checkPersonSql);

            checkPersonPs.setInt(1, personId);

            ResultSet personRs =
                    checkPersonPs.executeQuery();

            if (!personRs.next()) {

                System.out.println(
                        "PERSON NOT FOUND!"
                );

                conn.close();

                return false;
            }

            // =========================
            // CHECK USER EXISTS
            // =========================

            String checkUserSql =
                    "SELECT * FROM user " +
                            "WHERE user_id = ?";

            PreparedStatement checkUserPs =
                    conn.prepareStatement(checkUserSql);

            checkUserPs.setInt(1, userId);

            ResultSet userRs =
                    checkUserPs.executeQuery();

            if (userRs.next()) {

                System.out.println(
                        "USER ALREADY EXISTS!"
                );

                conn.close();

                return false;
            }

            // =========================
            // USER DATA
            // =========================

            String registrationDate =
                    LocalDate.now().toString();

            double totalBalance =
                    0.0;

            // =========================
            // INSERT USER
            // =========================

            String insertUserSql =
                    "INSERT INTO user " +
                            "(user_id, registration_date, " +
                            "account_status, total_balance, person_id) " +
                            "VALUES (?,?,?,?,?)";

            PreparedStatement insertUserPs =
                    conn.prepareStatement(insertUserSql);

            insertUserPs.setInt(1, userId);

            insertUserPs.setString(2, registrationDate);

            insertUserPs.setString(3, accountStatus);

            insertUserPs.setDouble(4, totalBalance);

            insertUserPs.setInt(5, personId);

            insertUserPs.executeUpdate();

            // =========================
            // CREATE ACCOUNT
            // =========================

            Random random =
                    new Random();

            int accountId =
                    random.nextInt(900000) + 1000;

            String accountNumber =
                    "BS" + accountId;

            double balance =
                    0.0;

            String accountType =
                    "savings";

            String openDate =
                    LocalDate.now().toString();

            String status =
                    "active";

            String currency =
                    "ILS";

            String iban =
                    "PS" + accountId + "BANK";

            String insertAccountSql =
                    "INSERT INTO account " +
                            "(account_id, account_number, balance, " +
                            "account_type, open_date, status, " +
                            "currency, iban, user_id) " +
                            "VALUES (?,?,?,?,?,?,?,?,?)";

            PreparedStatement accountPs =
                    conn.prepareStatement(insertAccountSql);

            accountPs.setInt(1, accountId);

            accountPs.setString(2, accountNumber);

            accountPs.setDouble(3, balance);

            accountPs.setString(4, accountType);

            accountPs.setString(5, openDate);

            accountPs.setString(6, status);

            accountPs.setString(7, currency);

            accountPs.setString(8, iban);

            accountPs.setInt(9, userId);

            accountPs.executeUpdate();

            conn.close();

            System.out.println(
                    "USER CREATED SUCCESSFULLY!"
            );

            System.out.println(
                    "ACCOUNT CREATED SUCCESSFULLY!"
            );

            return true;

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // SEARCH USER
    // =========================

    public static void searchUser(
            int userId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM user " +
                            "WHERE user_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "======================="
                );

                System.out.println(
                        "USER ID : " +
                                rs.getInt("user_id")
                );

                System.out.println(
                        "REGISTRATION DATE : " +
                                rs.getString("registration_date")
                );

                System.out.println(
                        "ACCOUNT STATUS : " +
                                rs.getString("account_status")
                );

                System.out.println(
                        "TOTAL BALANCE : " +
                                rs.getDouble("total_balance")
                );

                System.out.println(
                        "PERSON ID : " +
                                rs.getInt("person_id")
                );

            }

            else {

                System.out.println(
                        "USER NOT FOUND!"
                );
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE USER STATUS
    // =========================

    public static boolean updateStatus(

            int userId,
            String newStatus

    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE user " +
                            "SET account_status = ? " +
                            "WHERE user_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newStatus);

            ps.setInt(2, userId);

            int rows =
                    ps.executeUpdate();

            conn.close();

            if (rows > 0) {

                System.out.println(
                        "STATUS UPDATED!"
                );

                return true;
            }

            else {

                System.out.println(
                        "USER NOT FOUND!"
                );

                return false;
            }

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // UPDATE TOTAL BALANCE
    // =========================

    public static boolean updateTotalBalance(

            int userId,
            double newBalance

    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE user " +
                            "SET total_balance = ? " +
                            "WHERE user_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setDouble(1, newBalance);

            ps.setInt(2, userId);

            int rows =
                    ps.executeUpdate();

            conn.close();

            if (rows > 0) {

                System.out.println(
                        "BALANCE UPDATED!"
                );

                return true;
            }

            else {

                System.out.println(
                        "USER NOT FOUND!"
                );

                return false;
            }

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // DELETE USER
    // =========================

    public static boolean deleteUser(
            int userId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // DELETE ACCOUNTS
            // =========================

            String deleteAccountSql =
                    "DELETE FROM account " +
                            "WHERE user_id = ?";

            PreparedStatement accountPs =
                    conn.prepareStatement(deleteAccountSql);

            accountPs.setInt(1, userId);

            accountPs.executeUpdate();

            // =========================
            // DELETE USER
            // =========================

            String deleteUserSql =
                    "DELETE FROM user " +
                            "WHERE user_id = ?";

            PreparedStatement userPs =
                    conn.prepareStatement(deleteUserSql);

            userPs.setInt(1, userId);

            int rows =
                    userPs.executeUpdate();

            conn.close();

            if (rows > 0) {

                System.out.println(
                        "USER DELETED!"
                );

                return true;
            }

            else {

                System.out.println(
                        "USER NOT FOUND!"
                );

                return false;
            }

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // VIEW USER ACCOUNTS
    // =========================

    public static void viewUserAccounts(
            int userId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM account " +
                            "WHERE user_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            boolean found =
                    false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "======================="
                );

                System.out.println(
                        "ACCOUNT ID : " +
                                rs.getInt("account_id")
                );

                System.out.println(
                        "ACCOUNT NUMBER : " +
                                rs.getString("account_number")
                );

                System.out.println(
                        "BALANCE : " +
                                rs.getDouble("balance")
                );

                System.out.println(
                        "ACCOUNT TYPE : " +
                                rs.getString("account_type")
                );

                System.out.println(
                        "STATUS : " +
                                rs.getString("status")
                );

                System.out.println(
                        "CURRENCY : " +
                                rs.getString("currency")
                );

                System.out.println(
                        "IBAN : " +
                                rs.getString("iban")
                );
            }

            if (!found) {

                System.out.println(
                        "NO ACCOUNTS FOUND!"
                );
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // CHECK USER EXISTS
    // =========================

    public static boolean userExists(
            int userId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM user " +
                            "WHERE user_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            boolean exists =
                    rs.next();

            conn.close();

            return exists;

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}