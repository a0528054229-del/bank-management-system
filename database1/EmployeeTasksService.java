package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeTasksService {

    // =========================
    // CREATE TASK
    // =========================
    public static void createTask(
            int taskId,
            int employeeId,
            String taskTitle,
            String taskDescription,
            String assignedDate,
            String dueDate,
            String priorityLevel,
            String taskStatus,
            int assignedBy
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
            // CHECK PERSON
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
                    assignedBy
            );

            ResultSet personRs =
                    checkPersonPs.executeQuery();

            if (!personRs.next()) {

                System.out.println(
                        "❌ Assigned person not found!"
                );

                conn.close();

                return;
            }

            // =========================
            // INSERT TASK
            // =========================

            String sql =
                    "INSERT INTO EmployeeTasks " +
                            "VALUES (?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, taskId);

            ps.setInt(2, employeeId);

            ps.setString(3, taskTitle);

            ps.setString(4, taskDescription);

            ps.setString(5, assignedDate);

            ps.setString(6, dueDate);

            ps.setString(7, priorityLevel);

            ps.setString(8, taskStatus);

            ps.setInt(9, assignedBy);

            ps.executeUpdate();

            System.out.println(
                    "✅ Task created successfully!"
            );

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH TASK
    // =========================
    public static void searchTask(
            int taskId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM EmployeeTasks " +
                            "WHERE task_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, taskId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "======================="
                );

                System.out.println(
                        "Task ID: "
                                + rs.getInt("task_id")
                );

                System.out.println(
                        "Employee ID: "
                                + rs.getInt("employee_id")
                );

                System.out.println(
                        "Task Title: "
                                + rs.getString("task_title")
                );

                System.out.println(
                        "Description: "
                                + rs.getString("task_description")
                );

                System.out.println(
                        "Assigned Date: "
                                + rs.getDate("assigned_date")
                );

                System.out.println(
                        "Due Date: "
                                + rs.getDate("due_date")
                );

                System.out.println(
                        "Priority: "
                                + rs.getString("priority_level")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("task_status")
                );

                System.out.println(
                        "Assigned By: "
                                + rs.getInt("assigned_by")
                );

            } else {

                System.out.println(
                        "❌ Task not found!"
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE TASK STATUS
    // =========================
    public static void updateTaskStatus(
            int taskId,
            String newStatus
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE EmployeeTasks " +
                            "SET task_status = ? " +
                            "WHERE task_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newStatus);

            ps.setInt(2, taskId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Task updated!"
                );

            } else {

                System.out.println(
                        "❌ Task not found!"
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DELETE TASK
    // =========================
    public static void deleteTask(
            int taskId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM EmployeeTasks " +
                            "WHERE task_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, taskId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Task deleted!"
                );

            } else {

                System.out.println(
                        "❌ Task not found!"
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW EMPLOYEE TASKS
    // =========================
    public static void viewEmployeeTasks(
            int employeeId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM EmployeeTasks " +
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
                        "Task ID: "
                                + rs.getInt("task_id")
                );

                System.out.println(
                        "Task Title: "
                                + rs.getString("task_title")
                );

                System.out.println(
                        "Priority: "
                                + rs.getString("priority_level")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("task_status")
                );

                System.out.println(
                        "Due Date: "
                                + rs.getDate("due_date")
                );
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}