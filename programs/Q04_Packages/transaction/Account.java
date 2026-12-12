package transaction;

public class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited Rs. %.2f into Account %s.%n", amount, accountNumber);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }
        if (amount > balance) {
            System.out.printf("Insufficient balance in Account %s for withdrawal of Rs. %.2f.%n",
                    accountNumber, amount);
            return;
        }
        balance -= amount;
        System.out.printf("Withdrew Rs. %.2f from Account %s.%n", amount, accountNumber);
    }
}
