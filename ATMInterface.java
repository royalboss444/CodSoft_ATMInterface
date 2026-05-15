import java.util.Scanner;

public class ATMInterface {
    private final ATM atm;
    private final Scanner scanner;
    private boolean isRunning = true;

    public ATMInterface() {
        this.atm = new ATM();
        this.scanner = new Scanner(System.in);
    }
}
