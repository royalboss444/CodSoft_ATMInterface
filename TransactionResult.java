public class TransactionResult {
    private final boolean success;
    private final String message;
    private final double currentBalance;

    public TransactionResult(boolean success, String message, double currentBalance) {
        this.success = success;
        this.message = message;
        this.currentBalance = currentBalance;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public double getCurrentBalance() { return currentBalance; }
}
