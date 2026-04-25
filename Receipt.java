import java.time.LocalDateTime;

public class Receipt {
    private String receiptId;
    private String atmId;
    private String maskedAccount;
    private TransactionType transactionType;
    private double amount;
    private double balance;
    private LocalDateTime timestamp;
    private String note;

    private static String maskAccountNumber(String acc) {
        if (acc == null || acc.length() <= 4) return "****";
        return "****" + acc.substring(acc.length() - 4);
    }
}
