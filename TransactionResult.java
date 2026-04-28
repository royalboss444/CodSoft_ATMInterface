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

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public double getCurrentBalance() { return currentBalance; }
    public Receipt getReceipt() { return receipt; }
}
