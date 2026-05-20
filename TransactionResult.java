/**
 * Encapsulates the outcome of an ATM operation, returning execution status,
 * descriptive status message, resulting account balance, and optional receipt.
 */
public class TransactionResult {
    private final boolean success;
    private final String message;
    private final double currentBalance;
    private final Receipt receipt;

    public TransactionResult(boolean success, String message, double currentBalance) {
        this(success, message, currentBalance, null);
    }

    public TransactionResult(boolean success, String message, double currentBalance, Receipt receipt) {
        this.success = success;
        this.message = message;
        this.currentBalance = currentBalance;
        this.receipt = receipt;
    }

    public static TransactionResult ok(String message, double balance) {
        return new TransactionResult(true, message, balance, null);
    }

    public static TransactionResult ok(String message, double balance, Receipt receipt) {
        return new TransactionResult(true, message, balance, receipt);
    }

    public static TransactionResult error(String message, double balance) {
        return new TransactionResult(false, message, balance, null);
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public double getCurrentBalance() { return currentBalance; }
    public double getBalance() { return currentBalance; }
    public Receipt getReceipt() { return receipt; }

    @Override
    public String toString() {
        return String.format("TransactionResult[success=%b, message='%s', balance=%.2f]",
                success, message, currentBalance);
    }
}
