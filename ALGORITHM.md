# Banking System Algorithm

## Main Algorithm

1. Start the program.
2. Initialize the HashMap to store account details.
3. Display the banking menu.
4. Ask the user to enter a choice.
5. If the choice is Create Account, enter account details and store them.
6. If the choice is View Account, retrieve and display account details.
7. If the choice is Deposit, add the amount to the account balance and record the transaction.
8. If the choice is Withdraw, check the available balance, subtract the amount, and record the transaction.
9. If the choice is Display All Accounts, display all stored accounts.
10. If the choice is Transaction History, display the transactions of the selected account.
11. If the choice is Exit, terminate the program.
12. Otherwise, display Invalid Choice.
13. Repeat the menu until the user chooses Exit.
14. Stop.

## Data Structures Used

- HashMap: Stores account number and Account object pairs.
- ArrayList: Stores transaction history for each account.
