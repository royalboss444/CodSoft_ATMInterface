import java.time.LocalDateTime;

public class Transaction {
    private String transactionId;
    private TransactionType type;
    private double amount;
    private double postBalance;
    private LocalDateTime timestamp;
    private String description;

    public Transaction(TransactionType type, double amount, double postBalance) {
        this(type, amount, postBalance, "");
    }

    public Transaction(TransactionType type, double amount, double postBalance, String description) {
        this.transactionId = "TXN-" + System.currentTimeMillis();
        this.type = type;
        this.amount = amount;
        this.postBalance = postBalance;
        this.timestamp = LocalDateTime.now();
        this.description = description;
    }

    public String getTransactionId() { return transactionId; }
    public TransactionType getType() { return type; }
    public double getAmount() { return amount; }
    public double getPostBalance() { return postBalance; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getDescription() { return description; }
}
