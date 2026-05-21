# Premium ATM Interface System

A comprehensive, professional-grade ATM simulation system built in Java featuring multi-account support, PIN authentication, inter-account transfers, denomination calculation, and formatted transaction receipts.

## Features

### Core Banking Operations
- ✅ **Check Balance**: Instant real-time balance inquiry.
- ✅ **Cash Withdrawal**: Enforces minimum/maximum limits and balance checks with Quick-Cash shortcuts ($20, $50, $100, $200).
- ✅ **Cash Deposit**: Enforces deposit boundaries ($5.00 – $10,000.00).
- ✅ **Fund Transfer**: Atomic inter-account fund transfers with automatic rollback on failure.
- ✅ **Bill Dispenser Simulation**: Calculates exact currency note denominations ($100, $50, $20, $10) for cash withdrawals.
- ✅ **Receipt Printing**: Formatted ASCII receipts with unique receipt IDs and account masking.
- ✅ **Statements**: View complete transaction history or a 5-item mini-statement.

### Security Architecture
- 🔒 **PIN Authentication**: 4-digit PIN verification before accessing banking services.
- 🔒 **Self-Service PIN Change**: Securely change PIN with current PIN verification and confirmation.
- 🔒 **Account Lockout Protection**: Automatic account locking after 3 consecutive failed PIN attempts.
- 🔒 **Input Validation**: Robust integer and double parsing rejecting negative values, malformed strings, and out-of-range options.
- 🔒 **Transaction Limits**: Enforced minimum and maximum thresholds on withdrawals and deposits.

---

## System Architecture

```
CodSoft_ATMInterface/
├── ATM.java                 # Central controller managing authentication & transactions
├── ATMInterface.java        # Interactive console UI & menu navigation
├── BankAccount.java         # Account model with balance, PIN, and transaction ledger
├── Transaction.java         # Immutable transaction record data model
├── TransactionResult.java   # Outcome response container with balance and receipt payload
├── Receipt.java             # ASCII receipt generator with account masking
├── AccountStatus.java       # Enum representing account lifecycle (ACTIVE, LOCKED, SUSPENDED)
├── TransactionType.java     # Enum covering DEPOSIT, WITHDRAWAL, TRANSFER, etc.
└── README.md                # System documentation and instructions
```

---

## Demo Accounts

The system initializes with three pre-configured demo bank accounts:

| Account Number | Account Holder | PIN | Initial Balance |
|:---:|:---:|:---:|:---:|
| `123456` | John Doe | `1234` | $5,000.00 |
| `789012` | Jane Smith | `5678` | $2,500.00 |
| `345678` | Robert Johnson | `9012` | $10,000.00 |

---

## How to Run

### 1. Compile
```bash
javac *.java
```

### 2. Run
```bash
java ATMInterface
```

---

## Menu Options

```text
==================== MAIN MENU ====================
 Logged in: John Doe | Account: 123456
---------------------------------------------------
 1. Check Account Balance
 2. Withdraw Cash (with Quick-Cash)
 3. Deposit Cash
 4. Transfer Funds to Another Account
 5. Transaction History & Mini-Statement
 6. Change Security PIN
 7. Logout / End Session
===================================================
```

---

## Technical Highlights

- **Object-Oriented Design**: Clean encapsulation, separation of concerns, and immutability where appropriate.
- **Defensive Copying**: Transaction history returns unmodifiable collections.
- **Atomic Operations**: Inter-account transfers perform safe debit and credit steps with rollback guarantee.
- **Java Standard Library**: Built purely on core Java (`java.time`, `java.util`, `java.util.Scanner`) without external dependencies.

---

**Developed with:** Java  
**Architecture:** Object-Oriented Design  
**Status:** Production Ready ✨
