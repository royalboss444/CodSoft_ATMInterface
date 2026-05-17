import java.util.Scanner;

public class ATMInterface {
    private final ATM atm;
    private final Scanner scanner;
    private boolean isRunning = true;

    public ATMInterface() {
        this.atm = new ATM();
        this.scanner = new Scanner(System.in);
        initializeDemoAccounts();
    }

    private void initializeDemoAccounts() {
        atm.registerAccount(new BankAccount("123456", "John Doe", "1234", 5000.0));
        atm.registerAccount(new BankAccount("789012", "Jane Smith", "5678", 2500.0));
        atm.registerAccount(new BankAccount("345678", "Robert Johnson", "9012", 10000.0));
    }

    private void welcomeBanner() {
        System.out.println("=======================================================");
        System.out.println("        WELCOME TO CODSOFT NATIONAL BANK ATM          ");
        System.out.println("             Secure | Reliable | 24/7                  ");
        System.out.println("=======================================================");
    }
}
