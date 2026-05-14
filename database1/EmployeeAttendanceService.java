package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeAttendanceService {

    // =========================
    // CREATE ATTENDANCE
    // =========================
    public static void createAttendance(
            int attendanceId,
            int employeeId,
            String attendanceDate,
            String checkIn,
            String checkOut,
            double workHours,
            String attendanceStatus,
            String notes
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // CHECK EMPLOYEE
            // =========================

            String checkSql =
                    "SELECT * FROM Employee " +
                            "WHERE employee_id = ?";

            PreparedStatement checkPs =
                    conn.prepareStatement(checkSql);

            checkPs.setInt(1, employeeId);

            ResultSet checkRs =
                    checkPs.executeQuery();

            if (!checkRs.next()) {

                System.out.println(
                        "❌ Employee not found!"
                );

                conn.close();

                return;
            }

            // =========================
            // INSERT ATTENDANCE
            // =========================

            String sql =
                    "INSERT INTO EmployeeAttendance " +
                            "VALUES (?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, attendanceId);

            ps.setInt(2, employeeId);

            ps.setString(3, attendanceDate);

            ps.setString(4, checkIn);

            ps.setString(5, checkOut);

            ps.setDouble(6, workHours);

            ps.setString(7, attendanceStatus);

            ps.setString(8, notes);

            ps.executeUpdate();

            System.out.println(
                    "✅ Attendance added successfully!"
            );

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH ATTENDANCE
    // =========================
    public static void searchAttendance(
            int attendanceId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM EmployeeAttendance " +
                            "WHERE attendance_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, attendanceId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "======================="
                );

                System.out.println(
                        "Attendance ID: "
                                + rs.getInt("attendance_id")
                );

                System.out.println(
                        "Employee ID: "
                                + rs.getInt("employee_id")
                );

                System.out.println(
                        "Attendance Date: "
                                + rs.getDate("attendance_date")
                );

                System.out.println(
                        "Check In: "
                                + rs.getTime("check_in")
                );

                System.out.println(
                        "Check Out: "
                                + rs.getTime("check_out")
                );

                System.out.println(
                        "Work Hours: "
                                + rs.getDouble("work_hours")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("attendance_status")
                );

                System.out.println(
                        "Notes: "
                                + rs.getString("notes")
                );

            } else {

                System.out.println(
                        "❌ Attendance not found!"
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE ATTENDANCE
    // =========================
    public static void updateAttendance(
            int attendanceId,
            String newStatus,
            String newNotes
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE EmployeeAttendance " +
                            "SET attendance_status = ?, " +
                            "notes = ? " +
                            "WHERE attendance_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newStatus);

            ps.setString(2, newNotes);

            ps.setInt(3, attendanceId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Attendance updated!"
                );

            } else {

                System.out.println(
                        "❌ Attendance not found!"
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DELETE ATTENDANCE
    // =========================
    public static void deleteAttendance(
            int attendanceId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM EmployeeAttendance " +
                            "WHERE attendance_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, attendanceId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Attendance deleted!"
                );

            } else {

                System.out.println(
                        "❌ Attendance not found!"
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW EMPLOYEE ATTENDANCE
    // =========================
    public static void viewEmployeeAttendance(
            int employeeId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM EmployeeAttendance " +
                            "WHERE employee_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, employeeId);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "======================="
                );

                System.out.println(
                        "Attendance ID: "
                                + rs.getInt("attendance_id")
                );

                System.out.println(
                        "Date: "
                                + rs.getDate("attendance_date")
                );

                System.out.println(
                        "Check In: "
                                + rs.getTime("check_in")
                );

                System.out.println(
                        "Check Out: "
                                + rs.getTime("check_out")
                );

                System.out.println(
                        "Work Hours: "
                                + rs.getDouble("work_hours")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("attendance_status")
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}