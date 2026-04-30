import java.util.*;

public class ATM {
    private final String atmId;
    private final String location;
    private final Map<String, BankAccount> accounts;

    public ATM() {
        this("ATM-CS-101", "CodSoft Downtown Branch");
    }

    public ATM(String atmId, String location) {
        this.atmId = atmId;
        this.location = location;
        this.accounts = new HashMap<>();
    }
}
