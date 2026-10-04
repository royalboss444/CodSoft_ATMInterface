import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Console-based user interface for the CodSoft ATM System.
 * Provides interactive login, balance inquiry, cash withdrawal with denomination
 * breakdown, cash deposit, fund transfer, mini-statements, and security PIN updates.
 */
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
        System.out.println("\n==================== MAIN MENU ====================");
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

    private void handleLogin() {
        System.out.println("\n================= ACCOUNT LOGIN =================");
        System.out.println(" Demo Accounts available: 123456 (PIN: 1234), 789012 (PIN: 5678), 345678 (PIN: 9012)");
        System.out.println("-------------------------------------------------");
        System.out.print(" Enter Account Number (or 'exit' to quit): ");
        String accNum = scanner.nextLine().trim();
        if (accNum.equalsIgnoreCase("exit")) {
            isRunning = false;
            return;
        }

        System.out.print(" Enter 4-digit PIN: ");
        String pin = scanner.nextLine().trim();

        TransactionResult result = atm.authenticate(accNum, pin);
        if (result.isSuccess()) {
            System.out.println("\n[+] " + result.getMessage());
        } else {
            System.out.println("\n[-] " + result.getMessage());
        }
    }

    private void handleCheckBalance() {
        TransactionResult result = atm.checkBalance();
        System.out.println("\n---------------- BALANCE INQUIRY ----------------");
        if (result.isSuccess()) {
            System.out.printf(" Current Available Balance: $%,.2f\n", result.getBalance());
        } else {
            System.out.println("[-] " + result.getMessage());
        }
        pressEnterToContinue();
    }

    private void handleWithdraw() {
        System.out.println("\n---------------- CASH WITHDRAWAL ----------------");
        System.out.printf(" Available Balance: $%,.2f | Min: $%,.2f | Max: $%,.2f\n",
                atm.getCurrentAccount().getBalance(), ATM.MIN_WITHDRAWAL, ATM.MAX_WITHDRAWAL);
        System.out.println(" Quick-Cash: [1] $20  [2] $50  [3] $100  [4] $200  [5] Custom Amount  [0] Cancel");
        int option = getIntInput(" Select option (0-5): ");

        double amount = 0.0;
        switch (option) {
            case 1: amount = 20.0; break;
            case 2: amount = 50.0; break;
            case 3: amount = 100.0; break;
            case 4: amount = 200.0; break;
            case 5:
                amount = getDoubleInput(" Enter custom withdrawal amount: $");
                break;
            case 0:
                System.out.println("[*] Withdrawal cancelled.");
                return;
            default:
                System.out.println("[-] Invalid option selected.");
                return;
        }

        TransactionResult result = atm.withdraw(amount);
        if (result.isSuccess()) {
            System.out.println("\n[+] " + result.getMessage());
            System.out.printf(" Remaining Balance: $%,.2f\n", result.getBalance());
            if (result.getReceipt() != null) {
                System.out.println(result.getReceipt().formatSlip());
            }
            if (amount == Math.floor(amount)) {
                Map<Integer, Integer> denom = atm.calculateDenominations((int) amount);
                System.out.println(" Bill Dispenser Summary:");
                for (Map.Entry<Integer, Integer> entry : denom.entrySet()) {
                    System.out.printf("   - %d x $%d bills\n", entry.getValue(), entry.getKey());
                }
            }
        } else {
            System.out.println("\n[-] " + result.getMessage());
        }
        pressEnterToContinue();
    }

    private void handleDeposit() {
        System.out.println("\n----------------- CASH DEPOSIT -----------------");
        System.out.printf(" Limits: Min $%,.2f | Max $%,.2f\n", ATM.MIN_DEPOSIT, ATM.MAX_DEPOSIT);
        double amount = getDoubleInput(" Enter deposit amount: $");

        TransactionResult result = atm.deposit(amount);
        if (result.isSuccess()) {
            System.out.println("\n[+] " + result.getMessage());
            System.out.printf(" Updated Balance: $%,.2f\n", result.getBalance());
            if (result.getReceipt() != null) {
                System.out.println(result.getReceipt().formatSlip());
            }
        } else {
            System.out.println("\n[-] " + result.getMessage());
        }
        pressEnterToContinue();
    }

    private void handleTransfer() {
        System.out.println("\n---------------- FUND TRANSFER -----------------");
        System.out.print(" Enter recipient account number: ");
        String recipientAcc = scanner.nextLine().trim();

        double amount = getDoubleInput(" Enter transfer amount: $");
        System.out.printf(" Confirm transfer of $%,.2f to account %s? (y/n): ", amount, recipientAcc);
        String confirm = scanner.nextLine().trim();
        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("[*] Transfer cancelled.");
            return;
        }

        TransactionResult result = atm.transfer(recipientAcc, amount);
        if (result.isSuccess()) {
            System.out.println("\n[+] " + result.getMessage());
            System.out.printf(" New Balance: $%,.2f\n", result.getBalance());
            if (result.getReceipt() != null) {
                System.out.println(result.getReceipt().formatSlip());
            }
        } else {
            System.out.println("\n[-] " + result.getMessage());
        }
        pressEnterToContinue();
    }

    private void handleTransactionHistory() {
        System.out.println("\n------------ TRANSACTION STATEMENTS ------------");
        System.out.println(" [1] Recent Mini-Statement (Last 5 transactions)");
        System.out.println(" [2] Complete Transaction History");
        int option = getIntInput(" Choose option (1-2): ");

        List<Transaction> list = (option == 1) ? atm.getMiniStatement() : atm.getTransactionHistory();
        if (list.isEmpty()) {
            System.out.println(" [*] No transactions recorded yet.");
        } else {
            System.out.println("\n" + "=".repeat(78));
            System.out.printf("%-14s | %-19s | %-16s | %10s | %10s\n",
                    "Txn ID", "Timestamp", "Type", "Amount", "Balance");
            System.out.println("-".repeat(78));
            for (Transaction tx : list) {
                System.out.printf("%-14s | %-19s | %-16s | $%9.2f | $%9.2f\n",
                        tx.getTransactionId(),
                        tx.getFormattedTimestamp(),
                        tx.getType().getDisplayName(),
                        tx.getAmount(),
                        tx.getPostBalance());
            }
            System.out.println("=".repeat(78));
        }
        pressEnterToContinue();
    }

    private void handleChangePin() {
        System.out.println("\n---------------- CHANGE SECURITY PIN ----------------");
        System.out.print(" Enter current 4-digit PIN: ");
        String currentPin = scanner.nextLine().trim();

        System.out.print(" Enter new 4-digit PIN: ");
        String newPin = scanner.nextLine().trim();

        System.out.print(" Re-enter new 4-digit PIN to confirm: ");
        String confirmPin = scanner.nextLine().trim();

        if (!newPin.equals(confirmPin)) {
            System.out.println("[-] PIN confirmation does not match. Operation cancelled.");
            pressEnterToContinue();
            return;
        }

        TransactionResult result = atm.changePin(currentPin, newPin);
        if (result.isSuccess()) {
            System.out.println("\n[+] " + result.getMessage());
        } else {
            System.out.println("\n[-] " + result.getMessage());
        }
        pressEnterToContinue();
    }

    private void handleLogout() {
        if (atm.isAuthenticated()) {
            System.out.println("\n[*] Thank you for banking with CodSoft National Bank!");
            System.out.println("    Session successfully terminated for account: " + atm.getCurrentAccount().getAccountNumber());
            atm.logout();
        }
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

    private void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    public void start() {
        welcomeBanner();
        while (isRunning) {
            if (!atm.isAuthenticated()) {
                handleLogin();
                continue;
            }

            displayMainMenu();
            int choice = getIntInput(" Enter your choice (1-7): ");

            switch (choice) {
                case 1: handleCheckBalance(); break;
                case 2: handleWithdraw(); break;
                case 3: handleDeposit(); break;
                case 4: handleTransfer(); break;
                case 5: handleTransactionHistory(); break;
                case 6: handleChangePin(); break;
                case 7: handleLogout(); break;
                default:
                    System.out.println("[-] Invalid menu choice. Please select an option between 1 and 7.");
            }
        }
        System.out.println("\n[+] ATM Application closed. Goodbye!");
    }

    public static void main(String[] args) {
        ATMInterface atmInterface = new ATMInterface();
        atmInterface.start();
    }
}
