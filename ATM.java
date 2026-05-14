import java.util.*;

/**
 * Controller class representing an Automated Teller Machine.
 * Coordinates multi-account management, authentication, withdrawal, deposit,
 * inter-account transfer, balance inquiries, and transaction receipt generation.
 */
public class ATM {
    public static final double MIN_WITHDRAWAL = 10.0;
    public static final double MAX_WITHDRAWAL = 5000.0;
    public static final double MIN_DEPOSIT = 5.0;
    public static final double MAX_DEPOSIT = 10000.0;

    private final String atmId;
    private final String location;
    private final Map<String, BankAccount> accounts;
    private BankAccount currentAccount;

    public ATM() {
        this("ATM-CS-101", "CodSoft Downtown Branch");
    }

    public ATM(String atmId, String location) {
        this.atmId = atmId;
        this.location = location;
        this.accounts = new HashMap<>();
        this.currentAccount = null;
    }

    public void registerAccount(BankAccount account) {
        if (account != null) {
            accounts.put(account.getAccountNumber(), account);
        }
    }

    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public boolean isAuthenticated() {
        return currentAccount != null;
    }

    public BankAccount getCurrentAccount() {
        return currentAccount;
    }

    public String getAtmId() { return atmId; }
    public String getLocation() { return location; }

    public TransactionResult authenticate(String accountNumber, String pin) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            return TransactionResult.error("Account not found. Please verify your account number.", 0.0);
        }
        if (account.isLocked()) {
            return TransactionResult.error("Account is LOCKED due to excessive failed attempts. Contact support.", account.getBalance());
        }
        if (account.verifyPin(pin)) {
            this.currentAccount = account;
            return TransactionResult.ok("Authentication successful. Welcome, " + account.getAccountHolderName() + "!", account.getBalance());
        } else {
            int remaining = BankAccount.MAX_FAILED_ATTEMPTS - account.getFailedAttempts();
            if (account.isLocked()) {
                return TransactionResult.error("Account is now LOCKED due to 3 consecutive failed PIN attempts.", 0.0);
            }
            return TransactionResult.error(String.format("Invalid PIN. Remaining attempts before lock: %d", remaining), 0.0);
        }
    }

    public TransactionResult withdraw(double amount) {
        if (!isAuthenticated()) {
            return TransactionResult.error("No active session. Please log in first.", 0.0);
        }
        if (amount < MIN_WITHDRAWAL) {
            return TransactionResult.error(String.format("Minimum withdrawal amount is $%,.2f.", MIN_WITHDRAWAL), currentAccount.getBalance());
        }
        if (amount > MAX_WITHDRAWAL) {
            return TransactionResult.error(String.format("Maximum withdrawal amount per transaction is $%,.2f.", MAX_WITHDRAWAL), currentAccount.getBalance());
        }
        if (amount > currentAccount.getBalance()) {
            return TransactionResult.error(String.format("Insufficient balance! Available balance is $%,.2f.", currentAccount.getBalance()), currentAccount.getBalance());
        }

        boolean success = currentAccount.withdraw(amount);
        if (success) {
            Receipt receipt = new Receipt(
                "RCP-" + (System.currentTimeMillis() % 1000000),
                atmId,
                currentAccount.getAccountNumber(),
                TransactionType.WITHDRAWAL,
                amount,
                currentAccount.getBalance(),
                "Cash Dispensed"
            );
            return TransactionResult.ok(String.format("Successfully withdrew $%,.2f. Please collect your cash.", amount), currentAccount.getBalance(), receipt);
        } else {
            return TransactionResult.error("Withdrawal transaction failed.", currentAccount.getBalance());
        }
    }

    public TransactionResult deposit(double amount) {
        if (!isAuthenticated()) {
            return TransactionResult.error("No active session. Please log in first.", 0.0);
        }
        if (amount < MIN_DEPOSIT) {
            return TransactionResult.error(String.format("Minimum deposit amount is $%,.2f.", MIN_DEPOSIT), currentAccount.getBalance());
        }
        if (amount > MAX_DEPOSIT) {
            return TransactionResult.error(String.format("Maximum deposit limit per transaction is $%,.2f.", MAX_DEPOSIT), currentAccount.getBalance());
        }

        boolean success = currentAccount.deposit(amount);
        if (success) {
            Receipt receipt = new Receipt(
                "RCP-" + (System.currentTimeMillis() % 1000000),
                atmId,
                currentAccount.getAccountNumber(),
                TransactionType.DEPOSIT,
                amount,
                currentAccount.getBalance(),
                "Cash Deposit Accepted"
            );
            return TransactionResult.ok(String.format("Successfully deposited $%,.2f.", amount), currentAccount.getBalance(), receipt);
        } else {
            return TransactionResult.error("Deposit transaction failed.", currentAccount.getBalance());
        }
    }

    public TransactionResult transfer(String targetAccountNumber, double amount) {
        if (!isAuthenticated()) {
            return TransactionResult.error("No active session. Please log in first.", 0.0);
        }
        if (targetAccountNumber == null || targetAccountNumber.trim().isEmpty()) {
            return TransactionResult.error("Target account number cannot be empty.", currentAccount.getBalance());
        }
        if (targetAccountNumber.equals(currentAccount.getAccountNumber())) {
            return TransactionResult.error("Cannot transfer funds to the same account.", currentAccount.getBalance());
        }
        BankAccount targetAccount = accounts.get(targetAccountNumber);
        if (targetAccount == null) {
            return TransactionResult.error("Recipient account not found.", currentAccount.getBalance());
        }
        if (targetAccount.isLocked()) {
            return TransactionResult.error("Recipient account is locked and cannot receive funds.", currentAccount.getBalance());
        }
        if (amount < MIN_DEPOSIT) {
            return TransactionResult.error(String.format("Minimum transfer amount is $%,.2f.", MIN_DEPOSIT), currentAccount.getBalance());
        }
        if (amount > currentAccount.getBalance()) {
            return TransactionResult.error(String.format("Insufficient funds! Available balance: $%,.2f.", currentAccount.getBalance()), currentAccount.getBalance());
        }

        // Atomic transfer: debit sender, credit recipient
        boolean debitSuccess = currentAccount.withdraw(amount);
        if (!debitSuccess) {
            return TransactionResult.error("Transfer failed: could not debit source account.", currentAccount.getBalance());
        }
        boolean creditSuccess = targetAccount.deposit(amount);
        if (!creditSuccess) {
            // Rollback
            currentAccount.deposit(amount);
            return TransactionResult.error("Transfer failed: could not credit target account. Balance restored.", currentAccount.getBalance());
        }

        Receipt receipt = new Receipt(
            "RCP-" + (System.currentTimeMillis() % 1000000),
            atmId,
            currentAccount.getAccountNumber(),
            TransactionType.TRANSFER_OUT,
            amount,
            currentAccount.getBalance(),
            "Transferred to Acc #" + targetAccount.getAccountNumber() + " (" + targetAccount.getAccountHolderName() + ")"
        );

        return TransactionResult.ok(String.format("Transferred $%,.2f to %s (Acc: %s).",
                amount, targetAccount.getAccountHolderName(), targetAccountNumber), currentAccount.getBalance(), receipt);
    }

    public TransactionResult checkBalance() {
        if (!isAuthenticated()) {
            return TransactionResult.error("No active session.", 0.0);
        }
        currentAccount.recordTransaction(TransactionType.BALANCE_INQUIRY, 0.0, "Balance Inquiry Check");
        return TransactionResult.ok("Balance retrieved successfully.", currentAccount.getBalance());
    }

    public List<Transaction> getTransactionHistory() {
        if (!isAuthenticated()) return Collections.emptyList();
        return currentAccount.getTransactionHistory();
    }

    public List<Transaction> getMiniStatement() {
        if (!isAuthenticated()) return Collections.emptyList();
        return currentAccount.getRecentTransactions(5);
    }

    public TransactionResult changePin(String currentPin, String newPin) {
        if (!isAuthenticated()) {
            return TransactionResult.error("No active session.", 0.0);
        }
        boolean success = currentAccount.changePin(currentPin, newPin);
        if (success) {
            return TransactionResult.ok("PIN changed successfully.", currentAccount.getBalance());
        } else {
            return TransactionResult.error("PIN change failed. Verify your current PIN and ensure new PIN is valid.", currentAccount.getBalance());
        }
    }

    public Map<Integer, Integer> calculateDenominations(int amount) {
        int[] notes = {100, 50, 20, 10};
        Map<Integer, Integer> result = new LinkedHashMap<>();
        int remaining = amount;
        for (int note : notes) {
            if (remaining >= note) {
                int count = remaining / note;
                result.put(note, count);
                remaining %= note;
            }
        }
        return result;
    }

    public void logout() {
        this.currentAccount = null;
    }
}
