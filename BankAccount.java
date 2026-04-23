import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a bank account with balance tracking, PIN authentication,
 * 3-strike lockout policy, and transaction ledger.
 */
public class BankAccount {
    /** Maximum consecutive failed PIN attempts allowed before locking. */
    public static final int MAX_FAILED_ATTEMPTS = 3;
    
    private final String accountNumber;
    private String accountHolderName;
    private String pin;
    private double balance;
    private AccountStatus status;
    private int failedAttempts;
    private final List<Transaction> transactionHistory;

    public BankAccount(String accountNumber, String pin, double initialBalance) {
        this(accountNumber, "Valued Customer", pin, initialBalance);
    }

    public BankAccount(String accountNumber, String accountHolderName, String pin, double initialBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = initialBalance;
        this.status = AccountStatus.ACTIVE;
        this.failedAttempts = 0;
        this.transactionHistory = new ArrayList<>();
        
        if (initialBalance > 0) {
            this.transactionHistory.add(new Transaction(
                TransactionType.DEPOSIT, initialBalance, initialBalance, "Initial Account Opening Deposit"
            ));
        }
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public void setAccountHolderName(String name) { this.accountHolderName = name; }
    public double getBalance() { return balance; }
    public AccountStatus getStatus() { return status; }
    public int getFailedAttempts() { return failedAttempts; }

    public boolean isLocked() {
        return status == AccountStatus.LOCKED;
    }

    public boolean verifyPin(String enteredPin) {
        if (isLocked()) {
            return false;
        }
        if (this.pin != null && this.pin.equals(enteredPin)) {
            failedAttempts = 0;
            return true;
        } else {
            failedAttempts++;
            if (failedAttempts >= MAX_FAILED_ATTEMPTS) {
                status = AccountStatus.LOCKED;
            }
            return false;
        }
    }

    public void unlockAccount() {
        this.status = AccountStatus.ACTIVE;
        this.failedAttempts = 0;
    }

    public boolean changePin(String currentPin, String newPin) {
        if (!verifyPin(currentPin)) {
            return false;
        }
        if (newPin == null || newPin.length() < 4) {
            return false;
        }
        this.pin = newPin;
        recordTransaction(TransactionType.PIN_CHANGE, 0.0, "Security PIN updated successfully");
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0 || isLocked()) {
            return false;
        }
        this.balance += amount;
        recordTransaction(TransactionType.DEPOSIT, amount, "Deposit to account");
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance || isLocked()) {
            return false;
        }
        this.balance -= amount;
        recordTransaction(TransactionType.WITHDRAWAL, amount, "ATM Cash Withdrawal");
        return true;
    }

    public void recordTransaction(TransactionType type, double amount, String description) {
        this.transactionHistory.add(new Transaction(type, amount, this.balance, description));
    }

    public List<Transaction> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    public List<Transaction> getRecentTransactions(int count) {
        int size = transactionHistory.size();
        int fromIndex = Math.max(0, size - count);
        return Collections.unmodifiableList(new ArrayList<>(transactionHistory.subList(fromIndex, size)));
    }

    @Override
    public String toString() {
        return String.format("Account[%s, Holder: %s, Balance: $%,.2f, Status: %s]",
                accountNumber, accountHolderName, balance, status);
    }
}
