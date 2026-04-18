import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents an immutable historical transaction record for a bank account.
 */
public class Transaction {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    private final String transactionId;
    private final TransactionType type;
    private final double amount;
    private final double postBalance;
    private final LocalDateTime timestamp;
    private final String description;

    public Transaction(TransactionType type, double amount, double postBalance) {
        this(type, amount, postBalance, "");
    }

    public Transaction(TransactionType type, double amount, double postBalance, String description) {
        this.transactionId = "TXN-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 900 + 100);
        this.type = type;
        this.amount = amount;
        this.postBalance = postBalance;
        this.timestamp = LocalDateTime.now();
        this.description = description;
    }

    public Transaction(String transactionId, TransactionType type, double amount, double postBalance, LocalDateTime timestamp, String description) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.postBalance = postBalance;
        this.timestamp = timestamp;
        this.description = description;
    }

    public String getTransactionId() { return transactionId; }
    public TransactionType getType() { return type; }
    public double getAmount() { return amount; }
    public double getPostBalance() { return postBalance; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getDescription() { return description; }

    public String getFormattedTimestamp() {
        return timestamp.format(FORMATTER);
    }

    @Override
    public String toString() {
        String desc = (description != null && !description.isEmpty()) ? " (" + description + ")" : "";
        return String.format("[%s] %-15s | Amount: $%,10.2f | Balance: $%,10.2f%s",
                getFormattedTimestamp(), type.getDisplayName(), amount, postBalance, desc);
    }
}
