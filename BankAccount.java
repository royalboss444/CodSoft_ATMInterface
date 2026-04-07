public class BankAccount {
    public static final int MAX_FAILED_ATTEMPTS = 3;

    String accountNumber;
    String accountHolderName;
    String pin;
    double balance;
    int failedAttempts = 0;

    public BankAccount(String accountNumber, String pin, double initialBalance) {
        this(accountNumber, "Valued Customer", pin, initialBalance);
    }

    public BankAccount(String accountNumber, String accountHolderName, String pin, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public double getBalance() { return balance; }
    public int getFailedAttempts() { return failedAttempts; }

    public boolean verifyPin(String enteredPin) {
        return this.pin != null && this.pin.equals(enteredPin);
    }
}
