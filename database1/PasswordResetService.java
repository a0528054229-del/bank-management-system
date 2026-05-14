package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;

public class PasswordResetService {

    // =========================
    // REQUEST PASSWORD RESET
    // =========================
    public static void requestReset(
            int personId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            int code =
                    new Random().nextInt(9000) + 1000;

            String sql =
                    "INSERT INTO PasswordReset " +
                            "VALUES (?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, code);

            java.sql.Date currentDate =
                    new java.sql.Date(
                            System.currentTimeMillis()
                    );

            java.sql.Time currentTime =
                    new java.sql.Time(
                            System.currentTimeMillis()
                    );

            ps.setDate(2, currentDate);

            ps.setTime(3, currentTime);

            ps.setString(
                    4,
                    String.valueOf(code)
            );

            ps.setTime(5, currentTime);

            ps.setString(6, "pending");

            ps.setString(7, "email");

            ps.setInt(8, personId);

            ps.executeUpdate();

            System.out.println(
                    "✅ Verification Code: " + code
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // VERIFY RESET CODE
    // =========================
    public static boolean verifyCode(
            int resetId,
            String code
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM PasswordReset " +
                            "WHERE reset_id = ? " +
                            "AND verification_code = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, resetId);

            ps.setString(2, code);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "✅ Code verified!"
                );

                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // RESET PASSWORD
    // =========================
    public static void resetPassword(
            int personId,
            String newPassword
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE Person " +
                            "SET password = ? " +
                            "WHERE person_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, newPassword);

            ps.setInt(2, personId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Password updated!"
                );

            } else {

                System.out.println(
                        "❌ Person not found!"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}