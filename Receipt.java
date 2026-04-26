import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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

    public String formatSlip() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================
");
        sb.append("           CODSOFT NATIONAL BANK        
");
        sb.append("            ATM TRANSACTION SLIP        
");
        sb.append("========================================
");
        sb.append(String.format(" Receipt Ref  : %s
", receiptId));
        sb.append(String.format(" Terminal ID  : %s
", atmId));
        sb.append(String.format(" Date & Time  : %s
", timestamp.format(FORMATTER)));
        sb.append(String.format(" Account No.  : %s
", maskedAccount));
        sb.append(String.format(" Transaction  : %s
", transactionType.getDisplayName()));
        if (amount > 0) {
            sb.append(String.format(" Amount       : $%,.2f
", amount));
        }
        sb.append(String.format(" Avail Balance: $%,.2f
", balance));
        if (note != null && !note.isEmpty()) {
            sb.append(String.format(" Note         : %s
", note));
        }
        sb.append("----------------------------------------
");
        sb.append("     Thank you for banking with us!     
");
        sb.append("========================================
");
        return sb.toString();
    }
}
