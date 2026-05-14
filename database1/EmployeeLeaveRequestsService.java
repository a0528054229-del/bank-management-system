package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeLeaveRequestsService {

    // =========================
    // CREATE LEAVE REQUEST
    // =========================
    public static void createLeaveRequest(
            int leaveId,
            int employeeId,
            String leaveType,
            String startDate,
            String endDate,
            int totalDays,
            String reason,
            String approvalStatus,
            int approvedBy
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            // =========================
            // CHECK EMPLOYEE
            // =========================

            String checkEmployeeSql =
                    "SELECT * FROM Employee " +
                            "WHERE employee_id = ?";

            PreparedStatement checkEmployeePs =
                    conn.prepareStatement(
                            checkEmployeeSql
                    );

            checkEmployeePs.setInt(
                    1,
                    employeeId
            );

            ResultSet employeeRs =
                    checkEmployeePs.executeQuery();

            if (!employeeRs.next()) {

                System.out.println(
                        "❌ Employee not found!"
                );

                conn.close();

                return;
            }

            // =========================
            // CHECK APPROVED BY
            // =========================

            String checkPersonSql =
                    "SELECT * FROM Person " +
                            "WHERE person_id = ?";

            PreparedStatement checkPersonPs =
                    conn.prepareStatement(
                            checkPersonSql
                    );

            checkPersonPs.setInt(
                    1,
                    approvedBy
            );

            ResultSet personRs =
                    checkPersonPs.executeQuery();

            if (!personRs.next()) {

                System.out.println(
                        "❌ Manager not found!"
                );

                conn.close();

                return;
            }

            // =========================
            // INSERT REQUEST
            // =========================

            String sql =
                    "INSERT INTO EmployeeLeaveRequests " +
                            "VALUES (?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, leaveId);

            ps.setInt(2, employeeId);

            ps.setString(3, leaveType);

            ps.setString(4, startDate);

            ps.setString(5, endDate);

            ps.setInt(6, totalDays);

            ps.setString(7, reason);

            ps.setString(8, approvalStatus);

            ps.setInt(9, approvedBy);

            ps.executeUpdate();

            System.out.println(
                    "✅ Leave request created successfully!"
            );

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH LEAVE REQUEST
    // =========================
    public static void searchLeaveRequest(
            int leaveId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM EmployeeLeaveRequests " +
                            "WHERE leave_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, leaveId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "======================="
                );

                System.out.println(
                        "Leave ID: "
                                + rs.getInt("leave_id")
                );

                System.out.println(
                        "Employee ID: "
                                + rs.getInt("employee_id")
                );

                System.out.println(
                        "Leave Type: "
                                + rs.getString("leave_type")
                );

                System.out.println(
                        "Start Date: "
                                + rs.getDate("start_date")
                );

                System.out.println(
                        "End Date: "
                                + rs.getDate("end_date")
                );

                System.out.println(
                        "Total Days: "
                                + rs.getInt("total_days")
                );

                System.out.println(
                        "Reason: "
                                + rs.getString("reason")
                );

                System.out.println(
                        "Approval Status: "
                                + rs.getString("approval_status")
                );

                System.out.println(
                        "Approved By: "
                                + rs.getInt("approved_by")
                );

            } else {

                System.out.println(
                        "❌ Leave request not found!"
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE APPROVAL STATUS
    // =========================
    public static void updateApprovalStatus(
            int leaveId,
            String newStatus
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE EmployeeLeaveRequests " +
                            "SET approval_status = ? " +
                            "WHERE leave_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newStatus);

            ps.setInt(2, leaveId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Leave request updated!"
                );

            } else {

                System.out.println(
                        "❌ Leave request not found!"
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DELETE LEAVE REQUEST
    // =========================
    public static void deleteLeaveRequest(
            int leaveId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM EmployeeLeaveRequests " +
                            "WHERE leave_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, leaveId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Leave request deleted!"
                );

            } else {

                System.out.println(
                        "❌ Leave request not found!"
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW EMPLOYEE LEAVES
    // =========================
    public static void viewEmployeeLeaves(
            int employeeId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM EmployeeLeaveRequests " +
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
                        "Leave ID: "
                                + rs.getInt("leave_id")
                );

                System.out.println(
                        "Leave Type: "
                                + rs.getString("leave_type")
                );

                System.out.println(
                        "Start Date: "
                                + rs.getDate("start_date")
                );

                System.out.println(
                        "End Date: "
                                + rs.getDate("end_date")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("approval_status")
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}