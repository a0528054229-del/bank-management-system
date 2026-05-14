package database1;

public class ValidationService {

    // =========================
    // VALIDATE EMAIL
    // =========================
    public static boolean isValidEmail(
            String email
    ) {

        return email.contains("@")
                &&
                email.contains(".");
    }

    // =========================
    // VALIDATE PASSWORD
    // =========================
    public static boolean isStrongPassword(
            String password
    ) {

        // PASSWORD MUST BE
        // AT LEAST 6 CHARACTERS

        return password.length() >= 6;
    }

    // =========================
    // VALIDATE AMOUNT
    // =========================
    public static boolean isPositiveAmount(
            double amount
    ) {

        return amount > 0;
    }

    // =========================
    // CHECK EMPTY FIELD
    // =========================
    public static boolean isEmptyField(
            String text
    ) {

        return text == null
                ||
                text.trim().isEmpty();
    }

    // =========================
    // VALIDATE USERNAME
    // =========================
    public static boolean isValidUsername(
            String username
    ) {

        // USERNAME MUST BE
        // AT LEAST 4 CHARACTERS

        return username.length() >= 4;
    }
}