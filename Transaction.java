import java.time.LocalDateTime;

public class Transaction {
    private String transactionId;
    private TransactionType type;
    private double amount;
    private double postBalance;
    private LocalDateTime timestamp;

    public Transaction(TransactionType type, double amount, double postBalance) {
        this.transactionId = "TXN-" + System.currentTimeMillis();
        this.type = type;
        this.amount = amount;
        this.postBalance = postBalance;
        this.timestamp = LocalDateTime.now();
    }

    public String getTransactionId() { return transactionId; }
    public TransactionType getType() { return type; }
    public double getAmount() { return amount; }
    public double getPostBalance() { return postBalance; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
