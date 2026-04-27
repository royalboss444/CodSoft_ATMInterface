import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a printable digital or physical ATM transaction receipt slip.
 */
public class Receipt {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    private final String receiptId;
    private final String atmId;
    private final String maskedAccount;
    private final TransactionType transactionType;
    private final double amount;
    private final double balance;
    private final LocalDateTime timestamp;
    private final String note;

    /**
     * Constructs a new transaction receipt.
     *
     * @param receiptId unique receipt reference identifier
     * @param atmId terminal identifier of ATM machine
     * @param accountNumber full account number (will be masked)
     * @param transactionType type of transaction performed
     * @param amount monetary value of transaction
     * @param balance current account balance after transaction
     * @param note descriptive remark or recipient info
     */
    public Receipt(String receiptId, String atmId, String accountNumber, TransactionType transactionType, double amount, double balance, String note) {
        this.receiptId = receiptId;
        this.atmId = atmId;
        this.maskedAccount = maskAccountNumber(accountNumber);
        this.transactionType = transactionType;
        this.amount = amount;
        this.balance = balance;
        this.timestamp = LocalDateTime.now();
        this.note = note;
    }

    /**
     * Masks account number for privacy and PCI-DSS compliance.
     * @param acc account number
     * @return masked account string
     */
    private static String maskAccountNumber(String acc) {
        if (acc == null || acc.length() <= 4) return "****";
        return "****" + acc.substring(acc.length() - 4);
    }

    public String getReceiptId() { return receiptId; }
    public String getAtmId() { return atmId; }
    public String getMaskedAccount() { return maskedAccount; }
    public TransactionType getTransactionType() { return transactionType; }
    public double getAmount() { return amount; }
    public double getBalance() { return balance; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getNote() { return note; }

    /**
     * Generates a styled ASCII receipt slip layout.
     * @return formatted receipt slip text
     */
    public String formatSlip() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("           CODSOFT NATIONAL BANK        \n");
        sb.append("            ATM TRANSACTION SLIP        \n");
        sb.append("========================================\n");
        sb.append(String.format(" Receipt Ref  : %s\n", receiptId));
        sb.append(String.format(" Terminal ID  : %s\n", atmId));
        sb.append(String.format(" Date & Time  : %s\n", timestamp.format(FORMATTER)));
        sb.append(String.format(" Account No.  : %s\n", maskedAccount));
        sb.append(String.format(" Transaction  : %s\n", transactionType.getDisplayName()));
        if (amount > 0) {
            sb.append(String.format(" Amount       : $%,.2f\n", amount));
        }
        sb.append(String.format(" Avail Balance: $%,.2f\n", balance));
        if (note != null && !note.isEmpty()) {
            sb.append(String.format(" Note         : %s\n", note));
        }
        sb.append("----------------------------------------\n");
        sb.append("     Thank you for banking with us!     \n");
        sb.append("========================================\n");
        return sb.toString();
    }
}
