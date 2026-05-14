package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ManagerService {

    // =========================
    // CREATE MANAGER
    // =========================
    public static void createManager(
            int managerId,
            String hireDate,
            String managementLevel,
            double bonus,
            String permissionLevel,
            int personId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "INSERT INTO Manager VALUES " +
                            "(?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, managerId);

            ps.setString(2, hireDate);

            ps.setString(3, managementLevel);

            ps.setDouble(4, bonus);

            ps.setString(5, permissionLevel);

            ps.setInt(6, personId);

            ps.executeUpdate();

            System.out.println(
                    "✅ Manager created successfully!"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH MANAGER
    // =========================
    public static void searchManager(
            int managerId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM Manager " +
                            "WHERE manager_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, managerId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Manager ID: "
                                + rs.getInt("manager_id")
                );

                System.out.println(
                        "Hire Date: "
                                + rs.getDate("hire_date")
                );

                System.out.println(
                        "Management Level: "
                                + rs.getString("management_level")
                );

                System.out.println(
                        "Bonus: "
                                + rs.getDouble("bonus")
                );

                System.out.println(
                        "Permission Level: "
                                + rs.getString("permission_level")
                );

                System.out.println(
                        "Person ID: "
                                + rs.getInt("person_id")
                );

            } else {

                System.out.println(
                        "❌ Manager not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE BONUS
    // =========================
    public static void updateBonus(
            int managerId,
            double newBonus
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE Manager " +
                            "SET bonus = ? " +
                            "WHERE manager_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setDouble(1, newBonus);

            ps.setInt(2, managerId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Bonus updated!"
                );

            } else {

                System.out.println(
                        "❌ Manager not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // UPDATE PERMISSION LEVEL
    // =========================
    public static void updatePermissionLevel(
            int managerId,
            String newPermission
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE Manager " +
                            "SET permission_level = ? " +
                            "WHERE manager_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newPermission);

            ps.setInt(2, managerId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Permission updated!"
                );

            } else {

                System.out.println(
                        "❌ Manager not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // DELETE MANAGER
    // =========================
    public static void deleteManager(
            int managerId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "DELETE FROM Manager " +
                            "WHERE manager_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, managerId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Manager deleted!"
                );

            } else {

                System.out.println(
                        "❌ Manager not found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW MANAGERS
    // =========================
    public static void viewManagers() {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM Manager";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Manager ID: "
                                + rs.getInt("manager_id")
                );

                System.out.println(
                        "Management Level: "
                                + rs.getString("management_level")
                );

                System.out.println(
                        "Bonus: "
                                + rs.getDouble("bonus")
                );

                System.out.println(
                        "Permission Level: "
                                + rs.getString("permission_level")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}