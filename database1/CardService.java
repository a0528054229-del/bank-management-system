package database1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CardService {

    // =========================
    // CREATE CARD
    // =========================
    public static void createCard(
            int cardId,
            String cardNumber,
            String cardType,
            String issueDate,
            String expiryDate,
            String cvv,
            String status,
            double dailyLimit,
            String cardName,
            int accountId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "INSERT INTO Card VALUES " +
                            "(?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, cardId);

            ps.setString(2, cardNumber);

            ps.setString(3, cardType);

            ps.setString(4, issueDate);

            ps.setString(5, expiryDate);

            ps.setString(6, cvv);

            ps.setString(7, status);

            ps.setDouble(8, dailyLimit);

            ps.setString(9, cardName);

            ps.setInt(10, accountId);

            ps.executeUpdate();

            System.out.println(
                    "✅ Card created successfully!"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // SEARCH CARD
    // =========================
    public static void searchCard(
            int cardId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM Card " +
                            "WHERE card_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, cardId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Card Number: "
                                + rs.getString("card_number")
                );

                System.out.println(
                        "Card Type: "
                                + rs.getString("card_type")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("status")
                );

                System.out.println(
                        "Daily Limit: "
                                + rs.getDouble("daily_limit")
                );

                System.out.println(
                        "Account ID: "
                                + rs.getInt("account_id")
                );

            } else {

                System.out.println(
                        "❌ Card not found!"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // BLOCK CARD
    // =========================
    public static void blockCard(
            int cardId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE Card " +
                            "SET status = 'blocked' " +
                            "WHERE card_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, cardId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Card blocked!"
                );

            } else {

                System.out.println(
                        "❌ Card not found!"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // ACTIVATE CARD
    // =========================
    public static void activateCard(
            int cardId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "UPDATE Card " +
                            "SET status = 'active' " +
                            "WHERE card_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, cardId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "✅ Card activated!"
                );

            } else {

                System.out.println(
                        "❌ Card not found!"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // VIEW ACCOUNT CARDS
    // =========================
    public static void viewAccountCards(
            int accountId
    ) {

        try {

            Connection conn =
                    DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM Card " +
                            "WHERE account_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, accountId);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "===================="
                );

                System.out.println(
                        "Card Number: "
                                + rs.getString("card_number")
                );

                System.out.println(
                        "Type: "
                                + rs.getString("card_type")
                );

                System.out.println(
                        "Status: "
                                + rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}