package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionMonitoringService {

    // =========================
    // CREATE MONITORING RECORD
    // =========================
    public static void createMonitoring(
            int monitoringId,
            String monitoringDate,
            String monitoringTime,
            String status,
            String flagReason,
            String actionTaken,
            String riskLevel,
            int monitoredBy,
            int transactionId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "INSERT INTO TransactionMonitoring " +
                            "VALUES (?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, monitoringId);

            ps.setString(2, monitoringDate);

            ps.setString(3, monitoringTime);

            ps.setString(4, status);

            ps.setString(5, flagReason);

            ps.setString(6, actionTaken);

            ps.setString(7, riskLevel);

            ps.setInt(8, monitoredBy);

            ps.setInt(9, transactionId);

            ps.executeUpdate();

            System.out.println(
                    "✅ Monitoring record created!"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH MONITORING
    // =========================
    public static void searchMonitoring(
            int monitoringId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM TransactionMonitoring " +
                            "WHERE monitoring_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, monitoringId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Monitoring ID: "
                                + rs.getInt("monitoring_id")
                );

                System.out.println(
                        "Monitoring Date: "
                                + rs.getDate("monitoring_date")
                );

                System.out.println(
                        "Monitoring Time: "
                                + rs.getTime("monitoring_time")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("status")
                );

                System.out.println(
                        "Flag Reason: "
                                + rs.getString("flag_reason")
                );

                System.out.println(
                        "Action Taken: "
                                + rs.getString("action_taken")
                );

                System.out.println(
                        "Risk Level: "
                                + rs.getString("risk_level")
                );

                System.out.println(
                        "Monitored By: "
                                + rs.getInt("monitored_by")
                );

                System.out.println(
                        "Transaction ID: "
                                + rs.getInt("transaction_id")
                );

            } else {

                System.out.println(
                        "❌ Monitoring record not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE RISK LEVEL
    // =========================
    public static void updateRiskLevel(
            int monitoringId,
            String newRiskLevel
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE TransactionMonitoring " +
                            "SET risk_level = ? " +
                            "WHERE monitoring_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newRiskLevel);

            ps.setInt(2, monitoringId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Risk level updated!"
                );

            } else {

                System.out.println(
                        "❌ Monitoring record not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DELETE MONITORING RECORD
    // =========================
    public static void deleteMonitoring(
            int monitoringId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM TransactionMonitoring " +
                            "WHERE monitoring_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, monitoringId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Monitoring record deleted!"
                );

            } else {

                System.out.println(
                        "❌ Monitoring record not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW MONITORING RECORDS
    // =========================
    public static void viewMonitoringRecords() {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM TransactionMonitoring";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Monitoring ID: "
                                + rs.getInt("monitoring_id")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("status")
                );

                System.out.println(
                        "Risk Level: "
                                + rs.getString("risk_level")
                );

                System.out.println(
                        "Flag Reason: "
                                + rs.getString("flag_reason")
                );

                System.out.println(
                        "Transaction ID: "
                                + rs.getInt("transaction_id")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}