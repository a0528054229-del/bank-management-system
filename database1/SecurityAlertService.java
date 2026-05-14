package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SecurityAlertService {

    // =========================
    // CREATE SECURITY ALERT
    // =========================
    public static void createAlert(
            int alertId,
            String alertType,
            String alertDate,
            String alertTime,
            String severity,
            String status,
            String description,
            int personId,
            int accountId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "INSERT INTO SecurityAlert " +
                            "VALUES (?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, alertId);

            ps.setString(2, alertType);

            ps.setString(3, alertDate);

            ps.setString(4, alertTime);

            ps.setString(5, severity);

            ps.setString(6, status);

            ps.setString(7, description);

            ps.setInt(8, personId);

            ps.setInt(9, accountId);

            ps.executeUpdate();

            System.out.println(
                    "✅ Security alert created!"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH ALERT
    // =========================
    public static void searchAlert(
            int alertId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM SecurityAlert " +
                            "WHERE alert_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, alertId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Alert ID: "
                                + rs.getInt("alert_id")
                );

                System.out.println(
                        "Alert Type: "
                                + rs.getString("alert_type")
                );

                System.out.println(
                        "Alert Date: "
                                + rs.getDate("alert_date")
                );

                System.out.println(
                        "Alert Time: "
                                + rs.getTime("alert_time")
                );

                System.out.println(
                        "Severity: "
                                + rs.getString("severity")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("status")
                );

                System.out.println(
                        "Description: "
                                + rs.getString("description")
                );

                System.out.println(
                        "Person ID: "
                                + rs.getInt("person_id")
                );

                System.out.println(
                        "Account ID: "
                                + rs.getInt("account_id")
                );

            } else {

                System.out.println(
                        "❌ Alert not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE ALERT STATUS
    // =========================
    public static void updateAlertStatus(
            int alertId,
            String newStatus
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE SecurityAlert " +
                            "SET status = ? " +
                            "WHERE alert_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newStatus);

            ps.setInt(2, alertId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Alert status updated!"
                );

            } else {

                System.out.println(
                        "❌ Alert not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DELETE ALERT
    // =========================
    public static void deleteAlert(
            int alertId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM SecurityAlert " +
                            "WHERE alert_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, alertId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Alert deleted!"
                );

            } else {

                System.out.println(
                        "❌ Alert not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW SECURITY ALERTS
    // =========================
    public static void viewAlerts() {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM SecurityAlert";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Alert ID: "
                                + rs.getInt("alert_id")
                );

                System.out.println(
                        "Alert Type: "
                                + rs.getString("alert_type")
                );

                System.out.println(
                        "Severity: "
                                + rs.getString("severity")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("status")
                );

                System.out.println(
                        "Account ID: "
                                + rs.getInt("account_id")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}