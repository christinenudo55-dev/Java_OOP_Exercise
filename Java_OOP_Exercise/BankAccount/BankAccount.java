package BankAccount;
public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    protected double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposited ₱" + amount + ". New balance: ₱" + balance);
        } else {
            System.out.println("⚠️ Deposit amount must be positive.");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("💸 Withdrew ₱" + amount + ". Remaining balance: ₱" + balance);
        } else {
            System.out.println("⚠️ Invalid withdrawal amount or insufficient funds.");
        }
    }

    // Check balance
    public void checkBalance() {
        System.out.println("💰 Current balance: ₱" + balance);
    }

    // Display account info
    public void displayAccountInfo() {
        System.out.println("\n🏦 Account Information:");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: ₱" + balance);
    }
}
