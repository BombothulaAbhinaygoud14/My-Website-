# Banking Management System Using Java Collection Framework

A console-based educational banking application built with Java 17. It demonstrates account management and basic banking operations using the Java Collection Framework.

## Project overview

The application allows a user to:
- Create a savings or current account.
- Display all accounts and search by account number.
- Deposit and withdraw money.
- Transfer money between two accounts.
- View transaction history for an account.

This is an in-memory academic demonstration. It is not connected to a real bank and must not be used to store real customer or financial data.

## Technologies
- Java 17 (JDK 17)
- `HashMap<Long, BankAccount>` for account lookup by account number.
- `ArrayList<Transaction>` for transaction history.
- `ArrayList<BankAccount>` for a sorted display of accounts.
- Git and GitHub for version control.

## Repository structure

```text
banking-management-system/
├── src/
│   ├── Main.java
│   ├── BankAccount.java
│   ├── Transaction.java
│   └── BankService.java
├── README.md
└── .gitignore
```

## Requirements

Install JDK 17 or later and verify:

```bash
java -version
javac -version
```

## Compile and run

From the project root directory:

```bash
javac -d out src/*.java
java -cp out Main
```

## Menu

```text
1. Create Account
2. Display All Accounts
3. Search Account
4. Deposit Money
5. Withdraw Money
6. Transfer Money
7. View Transaction History
0. Exit
```

## Collection Framework usage

| Collection | Purpose |
|---|---|
| `HashMap<Long, BankAccount>` | Stores accounts and finds them by account number |
| `ArrayList<Transaction>` | Stores each account's transaction history |
| `ArrayList<BankAccount>` | Builds a sorted list for account display |

## Sample accounts

The program starts with three sample accounts:
- 1001001 — Abhinay — Savings — Rs. 5,000.00
- 1001002 — Jahnavi — Current — Rs. 8,500.00
- 1001003 — Sai Mahitha — Savings — Rs. 12,000.00

## Limitations
- Data is stored in memory and is lost when the program exits.
- No database, authentication, encryption, interest calculation, cheque processing, or real payment integration is included.
- The sample account holders and balances are demonstration data only.

## Author

B. Abhinay  
Project: Banking Management System Using Java Collection Framework
