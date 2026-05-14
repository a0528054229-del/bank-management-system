package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeService {

    // =========================
    // CREATE EMPLOYEE
    // =========================
    public static void createEmployee(
            int employeeId,
            String hireDate,
            String workShift,
            String position,
            String department,
            double salary,
            int personId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "INSERT INTO Employee VALUES " +
                            "(?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, employeeId);

            ps.setString(2, hireDate);

            ps.setString(3, workShift);

            ps.setString(4, position);

            ps.setString(5, department);

            ps.setDouble(6, salary);

            ps.setInt(7, personId);

            ps.executeUpdate();

            System.out.println(
                    "✅ Employee created successfully!"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH EMPLOYEE
    // =========================
    public static void searchEmployee(
            int employeeId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM Employee " +
                            "WHERE employee_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, employeeId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Employee ID: "
                                + rs.getInt("employee_id")
                );

                System.out.println(
                        "Hire Date: "
                                + rs.getDate("hire_date")
                );

                System.out.println(
                        "Work Shift: "
                                + rs.getString("work_shift")
                );

                System.out.println(
                        "Position: "
                                + rs.getString("position")
                );

                System.out.println(
                        "Department: "
                                + rs.getString("department")
                );

                System.out.println(
                        "Salary: "
                                + rs.getDouble("salary")
                );

                System.out.println(
                        "Person ID: "
                                + rs.getInt("person_id")
                );

            } else {

                System.out.println(
                        "❌ Employee not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE SALARY
    // =========================
    public static void updateSalary(
            int employeeId,
            double newSalary
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE Employee " +
                            "SET salary = ? " +
                            "WHERE employee_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setDouble(1, newSalary);

            ps.setInt(2, employeeId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Salary updated!"
                );

            } else {

                System.out.println(
                        "❌ Employee not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DELETE EMPLOYEE
    // =========================
    public static void deleteEmployee(
            int employeeId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM Employee " +
                            "WHERE employee_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, employeeId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Employee deleted!"
                );

            } else {

                System.out.println(
                        "❌ Employee not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW EMPLOYEES
    // =========================
    public static void viewEmployees() {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM Employee";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Employee ID: "
                                + rs.getInt("employee_id")
                );

                System.out.println(
                        "Position: "
                                + rs.getString("position")
                );

                System.out.println(
                        "Department: "
                                + rs.getString("department")
                );

                System.out.println(
                        "Salary: "
                                + rs.getDouble("salary")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}