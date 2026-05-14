package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BranchService {

    // =========================
    // CREATE BRANCH
    // =========================
    public static void createBranch(
            int branchId,
            String city,
            String street,
            String buildingNumber,
            String phoneNumber,
            String openTime,
            String closeTime
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "INSERT INTO Branch VALUES " +
                            "(?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, branchId);
            ps.setString(2, city);
            ps.setString(3, street);
            ps.setString(4, buildingNumber);
            ps.setString(5, phoneNumber);
            ps.setString(6, openTime);
            ps.setString(7, closeTime);

            ps.executeUpdate();

            System.out.println(
                    "✅ Branch created successfully!"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH BRANCH
    // =========================
    public static void searchBranch(
            int branchId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM Branch " +
                            "WHERE branch_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, branchId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Branch ID: " +
                                rs.getInt("branch_id")
                );

                System.out.println(
                        "City: " +
                                rs.getString("city")
                );

                System.out.println(
                        "Street: " +
                                rs.getString("street")
                );

                System.out.println(
                        "Phone: " +
                                rs.getString("phone_number")
                );

            } else {

                System.out.println(
                        "❌ Branch not found!"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}