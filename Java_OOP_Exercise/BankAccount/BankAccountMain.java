package BankAccount;
public class BankAccountMain {
    public static void main(String[] args) {
        // Create a regular bank account
        BankAccount account1 = new BankAccount("00112233", "Christine Nudo", 5000);
        account1.displayAccountInfo();
        account1.deposit(2000);
        account1.withdraw(1500);
        account1.checkBalance();

        // Create a savings account
        SavingsAccount savings = new SavingsAccount("00445566", "Michelle Nudo", 10000, 3.5);
        savings.displayAccountInfo();
        savings.deposit(5000);
        savings.applyInterest(); // Apply interest
        savings.checkBalance();
    }
}
