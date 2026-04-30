public class ATM {
    private String atmId;
    private String location;

    public ATM() {
        this("ATM-CS-101", "CodSoft Downtown Branch");
    }

    public ATM(String atmId, String location) {
        this.atmId = atmId;
        this.location = location;
    }
}
