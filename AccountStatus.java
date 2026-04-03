public enum AccountStatus {
    ACTIVE("Active"),
    LOCKED("Locked"),
    SUSPENDED("Suspended");

    private final String description;

    AccountStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
