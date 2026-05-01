import java.util.*;

public class ATM {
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
}
