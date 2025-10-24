package Bank;
public class BankMain {
    public static void main(String[] args) {
        // Create a Bank object
        Bank bank = new Bank();

        // Create Account objects
        Account acc1 = new Account("1001", "Christine Nudo", 5000);
        Account acc2 = new Account("1002", "Michelle Nudo", 8000);

        // Add accounts to the bank
        bank.addAccount(acc1);
        bank.addAccount(acc2);

        // Display all accounts
        bank.displayAllAccounts();

        // Deposit and withdraw money
        System.out.println("\nPerforming Transactions...");
        acc1.deposit(2000);
        acc2.withdraw(3000);

        // Display updated balances
        bank.displayAllAccounts();

        // Remove one account
        System.out.println("\nRemoving account...");
        bank.removeAccount("1002");

        // Display remaining accounts
        bank.displayAllAccounts();
    }
}