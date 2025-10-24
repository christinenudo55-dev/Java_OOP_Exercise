package Bank;
import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts;

    // Constructor
    public Bank() {
        accounts = new ArrayList<>();
    }

    // Add account
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added for " + account.getAccountHolder() + ".");
    }

    // Remove account
    public void removeAccount(String accountNumber) {
        boolean removed = false;
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(accountNumber)) {
                System.out.println("Account removed for " + accounts.get(i).getAccountHolder() + ".");
                accounts.remove(i);
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println("Account with number " + accountNumber + " not found.");
        }
    }

    // Find account by account number
    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    // Display all accounts
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts in the bank.");
        } else {
            System.out.println("\t**** Bank Accounts ****");
            for (Account acc : accounts) {
                acc.displayInfo();
            }
        }
    }
}