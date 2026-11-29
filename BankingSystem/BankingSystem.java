
import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

class Account {
    int accountNumber;
    String name;
    double balance;

    ArrayList<String> transactions = new ArrayList<>();

    Account(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;

        transactions.add("Account created. Initial balance: " + balance);
    }
}

public class BankingSystem {

    static HashMap<Integer, Account> accounts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;

                case 2:
                    viewAccount();
                    break;

                case 3:
                    deposit();
                    break;

                case 4:
                    withdraw();
                    break;

                case 5:
                    displayAllAccounts();
                    break;

                case 6:
                    transactionHistory();
                    break;

                case 7:
                    System.out.println("Thank you for using our Banking System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }

    static void createAccount() {
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        if (accounts.containsKey(number)) {
            System.out.println("Account already exists!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Balance cannot be negative!");
            return;
        }

        Account acc = new Account(number, name, balance);
        accounts.put(number, acc);

        System.out.println("Account created successfully!");
    }

    static void viewAccount() {
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        Account acc = accounts.get(number);

        if (acc != null) {
            System.out.println("Account Number: " + acc.accountNumber);
            System.out.println("Account Holder: " + acc.name);
            System.out.println("Balance: " + acc.balance);
        } else {
            System.out.println("Account not found!");
        }
    }

    static void deposit() {
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        Account acc = accounts.get(number);

        if (acc != null) {
            System.out.print("Enter Deposit Amount: ");
            double amount = sc.nextDouble();

            if (amount > 0) {
                acc.balance += amount;

                acc.transactions.add("Deposited: " + amount);

                System.out.println("Deposit successful!");
                System.out.println("New Balance: " + acc.balance);
            } else {
                System.out.println("Amount must be greater than zero!");
            }
        } else {
            System.out.println("Account not found!");
        }
    }

    static void withdraw() {
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        Account acc = accounts.get(number);

        if (acc != null) {
            System.out.print("Enter Withdrawal Amount: ");
            double amount = sc.nextDouble();

            if (amount > 0 && amount <= acc.balance) {
                acc.balance -= amount;

                acc.transactions.add("Withdrawn: " + amount);

                System.out.println("Withdrawal successful!");
                System.out.println("Remaining Balance: " + acc.balance);
            } else {
                System.out.println("Invalid amount or insufficient balance!");
            }
        } else {
            System.out.println("Account not found!");
        }
    }

    static void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available!");
            return;
        }

        for (Account acc : accounts.values()) {
            System.out.println("\nAccount Number: " + acc.accountNumber);
            System.out.println("Account Holder: " + acc.name);
            System.out.println("Balance: " + acc.balance);
        }
    }

    static void transactionHistory() {
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        Account acc = accounts.get(number);

        if (acc != null) {
            System.out.println("\n===== TRANSACTION HISTORY =====");

            for (String transaction : acc.transactions) {
                System.out.println(transaction);
            }
        } else {
            System.out.println("Account not found!");
        }
    }
}
