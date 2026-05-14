package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;

public class AccountService {

    // =========================
    // CREATE ACCOUNT FOR USER
    // =========================

    public static boolean createAccountForUser(
            int userId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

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

            if (!userRs.next()) {

                System.out.println(
                        "USER NOT FOUND!"
                );

                conn.close();

                return false;
            }

            // =========================
            // CHECK IF USER HAS ACCOUNT
            // =========================

            String checkAccountSql =
                    "SELECT * FROM account " +
                            "WHERE user_id = ?";

            PreparedStatement checkAccountPs =
                    conn.prepareStatement(checkAccountSql);

            checkAccountPs.setInt(1, userId);

            ResultSet accountRs =
                    checkAccountPs.executeQuery();

            if (accountRs.next()) {

                System.out.println(
                        "USER ALREADY HAS ACCOUNT!"
                );

                conn.close();

                return false;
            }

            // =========================
            // GENERATE ACCOUNT DATA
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
                    java.time.LocalDate.now().toString();

            String status =
                    "active";

            String currency =
                    "ILS";

            String iban =
                    "PS" + accountId + "BANK";

            // =========================
            // INSERT ACCOUNT
            // =========================

            String insertSql =
                    "INSERT INTO account " +
                            "(account_id, account_number, balance, " +
                            "account_type, open_date, status, " +
                            "currency, iban, user_id) " +
                            "VALUES (?,?,?,?,?,?,?,?,?)";

            PreparedStatement insertPs =
                    conn.prepareStatement(insertSql);

            insertPs.setInt(1, accountId);

            insertPs.setString(2, accountNumber);

            insertPs.setDouble(3, balance);

            insertPs.setString(4, accountType);

            insertPs.setString(5, openDate);

            insertPs.setString(6, status);

            insertPs.setString(7, currency);

            insertPs.setString(8, iban);

            insertPs.setInt(9, userId);

            insertPs.executeUpdate();

            // =========================
            // UPDATE USER TOTAL BALANCE
            // =========================

            updateUserTotalBalance(userId);

            conn.close();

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
    // CREATE ACCOUNTS FOR ALL USERS
    // =========================

    public static void createAccountsForAllUsers() {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT user_id FROM user";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                int userId =
                        rs.getInt("user_id");

                createAccountForUser(userId);
            }

            conn.close();

            System.out.println(
                    "ALL ACCOUNTS CREATED!"
            );

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // CHECK BALANCE
    // =========================

    public static double checkBalance(
            int accountId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT balance FROM account " +
                            "WHERE account_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, accountId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                double balance =
                        rs.getDouble("balance");

                conn.close();

                return balance;
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    // =========================
    // GET USER ID FROM ACCOUNT
    // =========================

    public static int getUserIdFromAccount(
            int accountId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT user_id FROM account " +
                            "WHERE account_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, accountId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                int userId =
                        rs.getInt("user_id");

                conn.close();

                return userId;
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }

        return -1;
    }

    // =========================
    // UPDATE USER TOTAL BALANCE
    // =========================

    public static void updateUserTotalBalance(
            int userId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // GET TOTAL BALANCE
            // =========================

            String totalSql =
                    "SELECT SUM(balance) AS total " +
                            "FROM account " +
                            "WHERE user_id = ?";

            PreparedStatement totalPs =
                    conn.prepareStatement(totalSql);

            totalPs.setInt(1, userId);

            ResultSet rs =
                    totalPs.executeQuery();

            double total =
                    0;

            if (rs.next()) {

                total =
                        rs.getDouble("total");
            }

            // =========================
            // UPDATE USER TABLE
            // =========================

            String updateSql =
                    "UPDATE user " +
                            "SET total_balance = ? " +
                            "WHERE user_id = ?";

            PreparedStatement updatePs =
                    conn.prepareStatement(updateSql);

            updatePs.setDouble(1, total);

            updatePs.setInt(2, userId);

            updatePs.executeUpdate();

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DEPOSIT
    // =========================

    public static boolean deposit(
            int accountId,
            double amount
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // CHECK ACCOUNT EXISTS
            // =========================

            String checkSql =
                    "SELECT * FROM account " +
                            "WHERE account_id = ?";

            PreparedStatement checkPs =
                    conn.prepareStatement(checkSql);

            checkPs.setInt(1, accountId);

            ResultSet rs =
                    checkPs.executeQuery();

            if (!rs.next()) {

                System.out.println(
                        "ACCOUNT NOT FOUND!"
                );

                conn.close();

                return false;
            }

            // =========================
            // GET CURRENT BALANCE
            // =========================

            double currentBalance =
                    rs.getDouble("balance");

            double newBalance =
                    currentBalance + amount;

            // =========================
            // UPDATE ACCOUNT BALANCE
            // =========================

            String updateSql =
                    "UPDATE account " +
                            "SET balance = ? " +
                            "WHERE account_id = ?";

            PreparedStatement updatePs =
                    conn.prepareStatement(updateSql);

            updatePs.setDouble(1, newBalance);

            updatePs.setInt(2, accountId);

            updatePs.executeUpdate();

            // =========================
            // UPDATE USER TOTAL BALANCE
            // =========================

            int userId =
                    rs.getInt("user_id");

            updateUserTotalBalance(userId);

            conn.close();

            System.out.println(
                    "DEPOSIT SUCCESSFUL!"
            );

            return true;

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // WITHDRAW
    // =========================

    public static boolean withdraw(
            int accountId,
            double amount
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String checkSql =
                    "SELECT * FROM account " +
                            "WHERE account_id = ?";

            PreparedStatement checkPs =
                    conn.prepareStatement(checkSql);

            checkPs.setInt(1, accountId);

            ResultSet rs =
                    checkPs.executeQuery();

            if (!rs.next()) {

                System.out.println(
                        "ACCOUNT NOT FOUND!"
                );

                conn.close();

                return false;
            }

            double currentBalance =
                    rs.getDouble("balance");

            if (amount > currentBalance) {

                System.out.println(
                        "INSUFFICIENT BALANCE!"
                );

                conn.close();

                return false;
            }

            double newBalance =
                    currentBalance - amount;

            String updateSql =
                    "UPDATE account " +
                            "SET balance = ? " +
                            "WHERE account_id = ?";

            PreparedStatement updatePs =
                    conn.prepareStatement(updateSql);

            updatePs.setDouble(1, newBalance);

            updatePs.setInt(2, accountId);

            updatePs.executeUpdate();

            int userId =
                    rs.getInt("user_id");

            updateUserTotalBalance(userId);

            conn.close();

            System.out.println(
                    "WITHDRAW SUCCESSFUL!"
            );

            return true;

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // TRANSFER MONEY
    // =========================

    public static boolean transferMoney(
            int fromAccount,
            int toAccount,
            double amount
    ) {

        try {

            if (fromAccount == toAccount) {

                System.out.println(
                        "SAME ACCOUNT!"
                );

                return false;
            }

            double senderBalance =
                    checkBalance(fromAccount);

            if (amount > senderBalance) {

                System.out.println(
                        "INSUFFICIENT BALANCE!"
                );

                return false;
            }

            boolean withdrawDone =
                    withdraw(fromAccount, amount);

            boolean depositDone =
                    deposit(toAccount, amount);

            if (withdrawDone && depositDone) {

                System.out.println(
                        "TRANSFER SUCCESSFUL!"
                );

                return true;
            }

        }

        catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // CLOSE ACCOUNT
    // =========================

    public static boolean closeAccount(
            int accountId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE account " +
                            "SET status = 'closed' " +
                            "WHERE account_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, accountId);

            int rows =
                    ps.executeUpdate();

            conn.close();

            if (rows > 0) {

                System.out.println(
                        "ACCOUNT CLOSED!"
                );

                return true;
            }

        }

        catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}