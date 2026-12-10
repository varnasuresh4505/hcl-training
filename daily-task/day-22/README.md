# Day 22 – SQL Transactions

## Objective
To understand and implement SQL transactions using COMMIT, ROLLBACK, and SAVEPOINT in MySQL.

## Topics Covered
- SQL Transactions
- START TRANSACTION
- COMMIT
- ROLLBACK
- SAVEPOINT
- ACID Properties
- Transaction Management

## Practical Implementation

### 1. Bank Transfer
Created an `accounts` table with sample bank account records.

Implemented a bank transfer:
- Deducted ₹2000 from Varna's account.
- Added ₹2000 to Priya's account.
- Used `COMMIT` to save the changes permanently.

### 2. ROLLBACK
Performed another bank transfer:
- Deducted ₹1000 from Priya's account.
- Added ₹1000 to Karthik's account.
- Used `ROLLBACK` to cancel the transaction.

Verified that the account balances remained unchanged.

### 3. SAVEPOINT
- Deducted ₹500 from Varna's account.
- Created a SAVEPOINT.
- Added ₹500 to Priya's account.
- Used `ROLLBACK TO SAVEPOINT` to undo the second update.
- Used `COMMIT` to save the remaining transaction.

## ACID Properties

| Property | Description |
|---|---|
| Atomicity | All operations succeed or none are applied. |
| Consistency | Maintains database consistency. |
| Isolation | Prevents transactions from interfering with each other. |
| Durability | Committed changes remain permanently saved. |

## Final Account Balances

| Account Holder | Final Balance |
|---|---:|
| Varna | ₹7500 |
| Priya | ₹7000 |
| Karthik | ₹7000 |


## Tools Used
- MySQL
- MySQL Workbench