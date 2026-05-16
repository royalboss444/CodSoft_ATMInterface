import java.util.Scanner;

public class ATMInterface {
    private final ATM atm;
    private final Scanner scanner;
    private boolean isRunning = true;

    public ATMInterface() {
        this.atm = new ATM();
        this.scanner = new Scanner(System.in);
    }

    private void welcomeBanner() {
        System.out.println("=======================================================");
        System.out.println("        WELCOME TO CODSOFT NATIONAL BANK ATM          ");
        System.out.println("             Secure | Reliable | 24/7                  ");
        System.out.println("=======================================================");
    }
}
