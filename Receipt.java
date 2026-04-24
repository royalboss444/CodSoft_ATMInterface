import java.time.LocalDateTime;

public class Receipt {
    private String receiptId;
    private String atmId;
    private String accountNumber;
    private TransactionType transactionType;
    private double amount;
    private double balance;
    private LocalDateTime timestamp;
    private String note;
}
