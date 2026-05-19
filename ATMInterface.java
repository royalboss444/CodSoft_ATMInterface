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

    private void displayMainMenu() {
        BankAccount acc = atm.getCurrentAccount();
        System.out.println("
==================== MAIN MENU ====================");
        System.out.println(String.format(" Logged in: %s | Account: %s", acc.getAccountHolderName(), acc.getAccountNumber()));
        System.out.println("---------------------------------------------------");
        System.out.println(" 1. Check Account Balance");
        System.out.println(" 2. Withdraw Cash (with Quick-Cash)");
        System.out.println(" 3. Deposit Cash");
        System.out.println(" 4. Transfer Funds to Another Account");
        System.out.println(" 5. Transaction History & Mini-Statement");
        System.out.println(" 6. Change Security PIN");
        System.out.println(" 7. Logout / End Session");
        System.out.println("===================================================");
    }

    private int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("[-] Invalid integer. Please enter a valid number.");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double val = Double.parseDouble(line);
                if (val >= 0) return val;
                System.out.println("[-] Amount cannot be negative.");
            } catch (NumberFormatException e) {
                System.out.println("[-] Invalid amount. Please enter a valid monetary value.");
            }
        }
    }
}
