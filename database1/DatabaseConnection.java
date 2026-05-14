package database1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://164.92.253.36:3306/modern_banking_operations_management_system?useSSL=false&allowPublicKeyRetrieval=true";

    private static final String USER =
            "12327275_project_db";

    private static final String PASSWORD =
            "33793593";

    public static Connection connect() {

        try {

            Connection conn =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

            System.out.println("Connected Successfully!");

            return conn;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}