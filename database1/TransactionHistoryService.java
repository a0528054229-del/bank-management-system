package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.Random;

public class TransactionHistoryService {

    // =========================
    // CREATE HISTORY
    // =========================

    public static boolean createHistory(

            String period,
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

            ResultSet checkRs =
                    checkPs.executeQuery();

            if (!checkRs.next()) {

                System.out.println(
                        "ACCOUNT NOT FOUND!"
                );

                conn.close();

                return false;
            }

            // =========================
            // GENERATE DATA
            // =========================

            int historyId =
                    new Random().nextInt(900000) + 1000;

            String generatedDate =
                    LocalDate.now().toString();

            // =========================
            // GET TOTAL TRANSACTIONS
            // =========================

            String countSql =
                    "SELECT COUNT(*) AS total " +
                            "FROM accounttransaction " +
                            "WHERE account_id = ?";

            PreparedStatement countPs =
                    conn.prepareStatement(countSql);

            countPs.setInt(1, accountId);

            ResultSet countRs =
                    countPs.executeQuery();

            int totalTransactions = 0;

            if (countRs.next()) {

                totalTransactions =
                        countRs.getInt("total");
            }

            // =========================
            // GET TOTAL AMOUNT
            // =========================

            String totalSql =
                    "SELECT SUM(amount) AS total_amount " +
                            "FROM accounttransaction " +
                            "WHERE account_id = ?";

            PreparedStatement totalPs =
                    conn.prepareStatement(totalSql);

            totalPs.setInt(1, accountId);

            ResultSet totalRs =
                    totalPs.executeQuery();

            double totalAmount = amount;

            if (totalRs.next()) {

                totalAmount =
                        totalRs.getDouble("total_amount");
            }

            // =========================
            // INSERT HISTORY
            // =========================

            String sql =
                    "INSERT INTO transactionhistory " +
                            "(history_id, generated_date, period, " +
                            "total_transactions, total_amount, account_id) " +
                            "VALUES (?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, historyId);

            ps.setString(2, generatedDate);

            ps.setString(3, period);

            ps.setInt(4, totalTransactions);

            ps.setDouble(5, totalAmount);

            ps.setInt(6, accountId);

            ps.executeUpdate();

            conn.close();

            System.out.println(
                    "TRANSACTION HISTORY CREATED!"
            );

            return true;

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // SEARCH HISTORY
    // =========================

    public static void searchHistory(
            int historyId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM transactionhistory " +
                            "WHERE history_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, historyId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "========================"
                );

                System.out.println(
                        "HISTORY ID : " +
                                rs.getInt("history_id")
                );

                System.out.println(
                        "GENERATED DATE : " +
                                rs.getString("generated_date")
                );

                System.out.println(
                        "PERIOD : " +
                                rs.getString("period")
                );

                System.out.println(
                        "TOTAL TRANSACTIONS : " +
                                rs.getInt("total_transactions")
                );

                System.out.println(
                        "TOTAL AMOUNT : " +
                                rs.getDouble("total_amount")
                );

                System.out.println(
                        "ACCOUNT ID : " +
                                rs.getInt("account_id")
                );

            }

            else {

                System.out.println(
                        "HISTORY NOT FOUND!"
                );
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW ACCOUNT HISTORY
    // =========================

    public static void viewAccountHistory(
            int accountId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM transactionhistory " +
                            "WHERE account_id = ? " +
                            "ORDER BY history_id DESC";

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
                        "HISTORY ID : " +
                                rs.getInt("history_id")
                );

                System.out.println(
                        "DATE : " +
                                rs.getString("generated_date")
                );

                System.out.println(
                        "PERIOD : " +
                                rs.getString("period")
                );

                System.out.println(
                        "TOTAL TRANSACTIONS : " +
                                rs.getInt("total_transactions")
                );

                System.out.println(
                        "TOTAL AMOUNT : " +
                                rs.getDouble("total_amount")
                );
            }

            if (!found) {

                System.out.println(
                        "NO HISTORY FOUND!"
                );
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE HISTORY SUMMARY
    // =========================

    public static boolean updateHistorySummary(
            int historyId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // GET ACCOUNT ID
            // =========================

            String getSql =
                    "SELECT account_id " +
                            "FROM transactionhistory " +
                            "WHERE history_id = ?";

            PreparedStatement getPs =
                    conn.prepareStatement(getSql);

            getPs.setInt(1, historyId);

            ResultSet rs =
                    getPs.executeQuery();

            if (!rs.next()) {

                System.out.println(
                        "HISTORY NOT FOUND!"
                );

                conn.close();

                return false;
            }

            int accountId =
                    rs.getInt("account_id");

            // =========================
            // COUNT TRANSACTIONS
            // =========================

            String countSql =
                    "SELECT COUNT(*) AS total " +
                            "FROM accounttransaction " +
                            "WHERE account_id = ?";

            PreparedStatement countPs =
                    conn.prepareStatement(countSql);

            countPs.setInt(1, accountId);

            ResultSet countRs =
                    countPs.executeQuery();

            int totalTransactions = 0;

            if (countRs.next()) {

                totalTransactions =
                        countRs.getInt("total");
            }

            // =========================
            // SUM AMOUNT
            // =========================

            String sumSql =
                    "SELECT SUM(amount) AS total_amount " +
                            "FROM accounttransaction " +
                            "WHERE account_id = ?";

            PreparedStatement sumPs =
                    conn.prepareStatement(sumSql);

            sumPs.setInt(1, accountId);

            ResultSet sumRs =
                    sumPs.executeQuery();

            double totalAmount = 0;

            if (sumRs.next()) {

                totalAmount =
                        sumRs.getDouble("total_amount");
            }

            // =========================
            // UPDATE HISTORY
            // =========================

            String updateSql =
                    "UPDATE transactionhistory " +
                            "SET total_transactions = ?, " +
                            "total_amount = ? " +
                            "WHERE history_id = ?";

            PreparedStatement updatePs =
                    conn.prepareStatement(updateSql);

            updatePs.setInt(1, totalTransactions);

            updatePs.setDouble(2, totalAmount);

            updatePs.setInt(3, historyId);

            int rows =
                    updatePs.executeUpdate();

            conn.close();

            if (rows > 0) {

                System.out.println(
                        "HISTORY UPDATED!"
                );

                return true;
            }

            else {

                System.out.println(
                        "UPDATE FAILED!"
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
    // DELETE HISTORY
    // =========================

    public static boolean deleteHistory(
            int historyId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM transactionhistory " +
                            "WHERE history_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, historyId);

            int rows =
                    ps.executeUpdate();

            conn.close();

            if (rows > 0) {

                System.out.println(
                        "HISTORY DELETED!"
                );

                return true;
            }

            else {

                System.out.println(
                        "HISTORY NOT FOUND!"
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
// ADD TRANSACTION HISTORY
// =========================

    public static void addTransactionHistory(
            int accountId,
            double amount
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // CHECK HISTORY EXISTS
            // =========================

            String checkSql =
                    "SELECT * FROM TransactionHistory " +
                            "WHERE account_id = ?";

            PreparedStatement checkPs =
                    conn.prepareStatement(checkSql);

            checkPs.setInt(1, accountId);

            ResultSet rs =
                    checkPs.executeQuery();

            // =========================
            // UPDATE EXISTING HISTORY
            // =========================

            if (rs.next()) {

                int historyId =
                        rs.getInt("history_id");

                int totalTransactions =
                        rs.getInt("total_transactions") + 1;

                double totalAmount =
                        rs.getDouble("total_amount") + amount;

                String updateSql =
                        "UPDATE TransactionHistory " +
                                "SET total_transactions = ?, " +
                                "total_amount = ?, " +
                                "generated_date = ? " +
                                "WHERE history_id = ?";

                PreparedStatement updatePs =
                        conn.prepareStatement(updateSql);

                updatePs.setInt(1, totalTransactions);

                updatePs.setDouble(2, totalAmount);

                updatePs.setString(
                        3,
                        java.time.LocalDate.now().toString()
                );

                updatePs.setInt(4, historyId);

                updatePs.executeUpdate();
            }

            // =========================
            // CREATE NEW HISTORY
            // =========================

            else {

                int historyId =
                        (int)(Math.random() * 900000) + 1000;

                String insertSql =
                        "INSERT INTO TransactionHistory " +
                                "VALUES (?,?,?,?,?,?)";

                PreparedStatement insertPs =
                        conn.prepareStatement(insertSql);

                insertPs.setInt(1, historyId);

                insertPs.setString(
                        2,
                        java.time.LocalDate.now().toString()
                );

                insertPs.setString(
                        3,
                        "Monthly"
                );

                insertPs.setInt(4, 1);

                insertPs.setDouble(5, amount);

                insertPs.setInt(6, accountId);

                insertPs.executeUpdate();
            }

            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }
}