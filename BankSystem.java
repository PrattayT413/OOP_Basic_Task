import java.util.ArrayList;

class Account {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public Account(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited. New Balance = " + balance);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println(amount + " withdrawn. New Balance = " + balance);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Account[Number=" + accountNumber + ", Holder=" + accountHolder + ", Balance=" + balance + "]";
    }
}

class Bank {
    private ArrayList<Account> accounts;

    // Constructor
    public Bank() {
        accounts = new ArrayList<>();
    }

    // Add account
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added: " + account);
    }

    // Remove account
    public void removeAccount(int accountNumber) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            accounts.remove(acc);
            System.out.println("Account removed: " + acc);
        } else {
            System.out.println("Account not found!");
        }
    }

    // Deposit money
    public void deposit(int accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    // Withdraw money
    public void withdraw(int accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    // Find account by account number
    private Account findAccount(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }

    // Show all accounts
    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
        } else {
            for (Account acc : accounts) {
                System.out.println(acc);
            }
        }
    }
}

// Main class to test
public class BankSystem {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Create accounts
        Account acc1 = new Account(101, "Alice", 5000);
        Account acc2 = new Account(102, "Bob", 3000);

        // Add accounts to bank
        bank.addAccount(acc1);
        bank.addAccount(acc2);

        // Perform operations
        bank.deposit(101, 2000);
        bank.withdraw(102, 1000);
        bank.withdraw(102, 5000); // should fail due to insufficient balance

        // Show all accounts
        bank.showAllAccounts();

        // Remove an account
        bank.removeAccount(101);
        bank.showAllAccounts();
    }
}
