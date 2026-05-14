package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerRecordsService {

    // =========================
    // CREATE CUSTOMER RECORD
    // =========================
    public static void createRecord(
            int recordId,
            String accessDate,
            String accessTime,
            String actionType,
            String notes,
            int employeeId,
            int userId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "INSERT INTO CustomerRecords " +
                            "VALUES (?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, recordId);

            ps.setString(2, accessDate);

            ps.setString(3, accessTime);

            ps.setString(4, actionType);

            ps.setString(5, notes);

            ps.setInt(6, employeeId);

            ps.setInt(7, userId);

            ps.executeUpdate();

            System.out.println(
                    "✅ Customer record created!"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH RECORD
    // =========================
    public static void searchRecord(
            int recordId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM CustomerRecords " +
                            "WHERE record_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, recordId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Record ID: "
                                + rs.getInt("record_id")
                );

                System.out.println(
                        "Access Date: "
                                + rs.getDate("access_date")
                );

                System.out.println(
                        "Access Time: "
                                + rs.getTime("access_time")
                );

                System.out.println(
                        "Action Type: "
                                + rs.getString("action_type")
                );

                System.out.println(
                        "Notes: "
                                + rs.getString("notes")
                );

                System.out.println(
                        "Employee ID: "
                                + rs.getInt("employee_id")
                );

                System.out.println(
                        "User ID: "
                                + rs.getInt("user_id")
                );

            } else {

                System.out.println(
                        "❌ Record not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE NOTES
    // =========================
    public static void updateNotes(
            int recordId,
            String newNotes
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE CustomerRecords " +
                            "SET notes = ? " +
                            "WHERE record_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newNotes);

            ps.setInt(2, recordId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Notes updated!"
                );

            } else {

                System.out.println(
                        "❌ Record not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DELETE RECORD
    // =========================
    public static void deleteRecord(
            int recordId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM CustomerRecords " +
                            "WHERE record_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, recordId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Record deleted!"
                );

            } else {

                System.out.println(
                        "❌ Record not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW CUSTOMER RECORDS
    // =========================
    public static void viewRecords() {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM CustomerRecords";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Record ID: "
                                + rs.getInt("record_id")
                );

                System.out.println(
                        "Action Type: "
                                + rs.getString("action_type")
                );

                System.out.println(
                        "Employee ID: "
                                + rs.getInt("employee_id")
                );

                System.out.println(
                        "User ID: "
                                + rs.getInt("user_id")
                );

                System.out.println(
                        "Notes: "
                                + rs.getString("notes")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}