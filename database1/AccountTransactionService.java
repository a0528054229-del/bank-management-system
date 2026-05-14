package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Random;
import java.util.UUID;

public class AccountTransactionService {

    // =========================
    // CREATE TRANSACTION
    // =========================

    public static boolean createTransaction(

            double amount,
            String transactionType,
            String status,
            int accountId,
            double balanceAfter,
            String description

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
            // GENERATE DATA
            // =========================

            int transactionId =
                    new Random().nextInt(900000) + 1000;

            String transactionDate =
                    LocalDate.now().toString();

            String transactionTime =
                    LocalTime.now()
                            .withNano(0)
                            .toString();

            String referenceNumber =
                    UUID.randomUUID()
                            .toString()
                            .substring(0,8)
                            .toUpperCase();

            // =========================
            // INSERT TRANSACTION
            // =========================

            String sql =
                    "INSERT INTO accounttransaction " +
                            "(transaction_id, amount, transaction_type, " +
                            "transaction_date, transaction_time, status, " +
                            "account_id, balance_after, description, " +
                            "reference_number) " +
                            "VALUES (?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, transactionId);

            ps.setDouble(2, amount);

            ps.setString(3, transactionType);

            ps.setString(4, transactionDate);

            ps.setString(5, transactionTime);

            ps.setString(6, status);

            ps.setInt(7, accountId);

            ps.setDouble(8, balanceAfter);

            ps.setString(9, description);

            ps.setString(10, referenceNumber);

            ps.executeUpdate();

            conn.close();

            System.out.println(
                    "TRANSACTION CREATED!"
            );

            System.out.println(
                    "REFERENCE : " +
                            referenceNumber
            );

            return true;

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // SEARCH TRANSACTION
    // =========================

    public static void searchTransaction(
            int transactionId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM accounttransaction " +
                            "WHERE transaction_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, transactionId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "========================"
                );

                System.out.println(
                        "TRANSACTION ID : " +
                                rs.getInt("transaction_id")
                );

                System.out.println(
                        "AMOUNT : " +
                                rs.getDouble("amount")
                );

                System.out.println(
                        "TYPE : " +
                                rs.getString("transaction_type")
                );

                System.out.println(
                        "DATE : " +
                                rs.getString("transaction_date")
                );

                System.out.println(
                        "TIME : " +
                                rs.getString("transaction_time")
                );

                System.out.println(
                        "STATUS : " +
                                rs.getString("status")
                );

                System.out.println(
                        "ACCOUNT ID : " +
                                rs.getInt("account_id")
                );

                System.out.println(
                        "BALANCE AFTER : " +
                                rs.getDouble("balance_after")
                );

                System.out.println(
                        "DESCRIPTION : " +
                                rs.getString("description")
                );

                System.out.println(
                        "REFERENCE : " +
                                rs.getString("reference_number")
                );

            }

            else {

                System.out.println(
                        "TRANSACTION NOT FOUND!"
                );
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW ACCOUNT TRANSACTIONS
    // =========================

    public static void viewTransactions(
            int accountId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM accounttransaction " +
                            "WHERE account_id = ? " +
                            "ORDER BY transaction_id DESC";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, accountId);

            ResultSet rs =
                    ps.executeQuery();

            boolean found =
                    false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "========================"
                );

                System.out.println(
                        "TRANSACTION ID : " +
                                rs.getInt("transaction_id")
                );

                System.out.println(
                        "TYPE : " +
                                rs.getString("transaction_type")
                );

                System.out.println(
                        "AMOUNT : " +
                                rs.getDouble("amount")
                );

                System.out.println(
                        "DATE : " +
                                rs.getString("transaction_date")
                );

                System.out.println(
                        "TIME : " +
                                rs.getString("transaction_time")
                );

                System.out.println(
                        "STATUS : " +
                                rs.getString("status")
                );

                System.out.println(
                        "BALANCE AFTER : " +
                                rs.getDouble("balance_after")
                );

                System.out.println(
                        "DESCRIPTION : " +
                                rs.getString("description")
                );

                System.out.println(
                        "REFERENCE : " +
                                rs.getString("reference_number")
                );
            }

            if (!found) {

                System.out.println(
                        "NO TRANSACTIONS FOUND!"
                );
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DELETE TRANSACTION
    // =========================

    public static boolean deleteTransaction(
            int transactionId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM accounttransaction " +
                            "WHERE transaction_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, transactionId);

            int rows =
                    ps.executeUpdate();

            conn.close();

            if (rows > 0) {

                System.out.println(
                        "TRANSACTION DELETED!"
                );

                return true;
            }

            else {

                System.out.println(
                        "TRANSACTION NOT FOUND!"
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
    // GET LAST TRANSACTION
    // =========================

    public static void getLastTransaction(
            int accountId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM accounttransaction " +
                            "WHERE account_id = ? " +
                            "ORDER BY transaction_id DESC " +
                            "LIMIT 1";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, accountId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "LAST TRANSACTION"
                );

                System.out.println(
                        "TYPE : " +
                                rs.getString("transaction_type")
                );

                System.out.println(
                        "AMOUNT : " +
                                rs.getDouble("amount")
                );

                System.out.println(
                        "STATUS : " +
                                rs.getString("status")
                );
            }

            else {

                System.out.println(
                        "NO TRANSACTIONS!"
                );
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }
}