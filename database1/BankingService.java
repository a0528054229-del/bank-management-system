package database1;

public class BankingService {

    // =========================
    // DEPOSIT
    // =========================

    public static boolean deposit(
            int accountId,
            double amount
    ) {

        try {

            // =========================
            // VALIDATION
            // =========================

            if (!ValidationService.isPositiveAmount(amount)) {

                System.out.println(
                        "❌ Invalid amount!"
                );

                return false;
            }

            // =========================
            // CURRENT BALANCE
            // =========================

            double currentBalance =
                    AccountService.checkBalance(
                            accountId
                    );

            double newBalance =
                    currentBalance + amount;

            // =========================
            // UPDATE ACCOUNT
            // =========================

            boolean updated =
                    AccountService.deposit(
                            accountId,
                            amount
                    );

            if (!updated) {

                System.out.println(
                        "❌ Deposit failed!"
                );

                return false;
            }

            // =========================
            // SAVE TRANSACTION
            // =========================

            AccountTransactionService.createTransaction(

                    amount,
                    "deposit",
                    "completed",
                    accountId,
                    newBalance,
                    "Money Deposit"

            );

            // =========================
            // UPDATE HISTORY
            // =========================

            TransactionHistoryService.addTransactionHistory(
                    accountId,
                    amount
            );

            System.out.println(
                    "✅ Deposit completed successfully!"
            );

            return true;

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // WITHDRAW
    // =========================

    public static boolean withdraw(
            int accountId,
            double amount
    ) {

        try {

            // =========================
            // VALIDATION
            // =========================

            if (!ValidationService.isPositiveAmount(amount)) {

                System.out.println(
                        "❌ Invalid amount!"
                );

                return false;
            }

            // =========================
            // CHECK BALANCE
            // =========================

            double currentBalance =
                    AccountService.checkBalance(
                            accountId
                    );

            if (amount > currentBalance) {

                System.out.println(
                        "❌ Insufficient balance!"
                );

                return false;
            }

            double newBalance =
                    currentBalance - amount;

            // =========================
            // UPDATE ACCOUNT
            // =========================

            boolean updated =
                    AccountService.withdraw(
                            accountId,
                            amount
                    );

            if (!updated) {

                System.out.println(
                        "❌ Withdraw failed!"
                );

                return false;
            }

            // =========================
            // SAVE TRANSACTION
            // =========================

            AccountTransactionService.createTransaction(

                    amount,
                    "withdraw",
                    "completed",
                    accountId,
                    newBalance,
                    "Money Withdraw"

            );

            // =========================
            // UPDATE HISTORY
            // =========================

            TransactionHistoryService.addTransactionHistory(
                    accountId,
                    amount
            );

            System.out.println(
                    "✅ Withdraw completed successfully!"
            );

            return true;

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================
    // TRANSFER
    // =========================

    public static boolean transfer(
            int senderAccount,
            int receiverAccount,
            double amount
    ) {

        try {

            // =========================
            // VALIDATION
            // =========================

            if (!ValidationService.isPositiveAmount(amount)) {

                System.out.println(
                        "❌ Invalid amount!"
                );

                return false;
            }

            if (senderAccount == receiverAccount) {

                System.out.println(
                        "❌ Same account!"
                );

                return false;
            }

            // =========================
            // CHECK BALANCE
            // =========================

            double senderBalance =
                    AccountService.checkBalance(
                            senderAccount
                    );

            if (amount > senderBalance) {

                System.out.println(
                        "❌ Insufficient balance!"
                );

                return false;
            }

            // =========================
            // UPDATE ACCOUNTS
            // =========================

            boolean withdrawDone =
                    AccountService.withdraw(
                            senderAccount,
                            amount
                    );

            boolean depositDone =
                    AccountService.deposit(
                            receiverAccount,
                            amount
                    );

            if (!withdrawDone || !depositDone) {

                System.out.println(
                        "❌ Transfer failed!"
                );

                return false;
            }

            // =========================
            // NEW BALANCE
            // =========================

            double newBalance =
                    AccountService.checkBalance(
                            senderAccount
                    );

            // =========================
            // SAVE TRANSACTION
            // =========================

            AccountTransactionService.createTransaction(

                    amount,
                    "transfer",
                    "completed",
                    senderAccount,
                    newBalance,
                    "Transfer To Account : "
                            + receiverAccount

            );

            // =========================
            // UPDATE HISTORY
            // =========================

            TransactionHistoryService.addTransactionHistory(
                    senderAccount,
                    amount
            );

            System.out.println(
                    "✅ Transfer completed successfully!"
            );

            return true;

        }

        catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}