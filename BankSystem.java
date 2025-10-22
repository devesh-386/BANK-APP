import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Class representing a bank account
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accNo, String holder, double initialBalance) {
        this.accountNumber = accNo;
        this.accountHolder = holder;
        this.balance = initialBalance;
    }

    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully. Current balance: ₹" + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Method to withdraw money
    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("₹" + amount + " withdrawn successfully. Current balance: ₹" + balance);
            } else {
                System.out.println("Insufficient balance!");
            }
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }

    // Method to check balance
    public void checkBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: ₹" + balance);
    }

    // Getter for account number
    public String getAccountNumber() {
        return accountNumber;
    }
}

// Main class
public class BankSystem {
    private static Map<String, BankAccount> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Bank Account Management ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    System.out.println("Exiting the system. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 5);
    }

    // Create a new bank account
    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }
        System.out.print("Enter Account Holder Name: ");
        String holder = sc.nextLine();
        System.out.print("Enter Initial Deposit: ₹");
        double balance = sc.nextDouble();
        sc.nextLine();
        BankAccount newAccount = new BankAccount(accNo, holder, balance);
        accounts.put(accNo, newAccount);
        System.out.println("Account created successfully!");
    }

    // Deposit money into an account
    private static void depositMoney() {
        BankAccount account = getAccount();
        if (account != null) {
            System.out.print("Enter amount to deposit: ₹");
            double amount = sc.nextDouble();
            sc.nextLine();
            account.deposit(amount);
        }
    }

    // Withdraw money from an account
    private static void withdrawMoney() {
        BankAccount account = getAccount();
        if (account != null) {
            System.out.print("Enter amount to withdraw: ₹");
            double amount = sc.nextDouble();
            sc.nextLine();
            account.withdraw(amount);
        }
    }

    // Check account balance
    private static void checkBalance() {
        BankAccount account = getAccount();
        if (account != null) {
            account.checkBalance();
        }
    }

    // Helper method to get account by account number
    private static BankAccount getAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        BankAccount account = accounts.get(accNo);
        if (account == null) {
            System.out.println("Account not found!");
        }
        return account;
    }
}
