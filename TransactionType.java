/**
 * Enumeration representing the different types of financial and administrative
 * transactions supported by the ATM system.
 */
public enum TransactionType {
    /** Cash deposited into account. */
    DEPOSIT("Deposit"),
    
    /** Cash withdrawn from account. */
    WITHDRAWAL("Withdrawal"),
    
    /** Outgoing transfer to another bank account. */
    TRANSFER_OUT("Transfer Out"),
    
    /** Incoming transfer received from another bank account. */
    TRANSFER_IN("Transfer In"),
    
    /** Balance inquiry query. */
    BALANCE_INQUIRY("Balance Inquiry"),
    
    /** Customer security PIN update. */
    PIN_CHANGE("PIN Change");

    private final String displayName;

    TransactionType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Retrieves human-readable label for transaction type.
     * @return display label
     */
    public String getDisplayName() {
        return displayName;
    }
}
