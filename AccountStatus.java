/**
 * Enumeration representing the operational status of a bank account.
 */
public enum AccountStatus {
    /** Account is operational with full privileges. */
    ACTIVE("Active"),
    
    /** Account locked due to repeated authentication failures. */
    LOCKED("Locked"),
    
    /** Account suspended administratively. */
    SUSPENDED("Suspended");

    private final String description;

    AccountStatus(String description) {
        this.description = description;
    }

    /**
     * Returns human-readable description of account status.
     * @return description string
     */
    public String getDescription() {
        return description;
    }
}
