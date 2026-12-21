
abstract class BankAccount {

    final int accountNumber;
    final double MIN_BALANCE = 1000;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance = balance - amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends BankAccount {

    double overdraftLimit = 5000;

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance + overdraftLimit >= amount) {
            balance = balance - amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }
}

public class BankAccountDemo {

    public static void main(String[] args) {

        SavingsAccount savings = new SavingsAccount(101, 10000);

        CurrentAccount current = new CurrentAccount(102, 5000);

        System.out.println("Savings Account");
        savings.deposit(2000);
        savings.withdraw(5000);
        savings.displayBalance();

        System.out.println();

        System.out.println("Current Account");
        current.deposit(3000);
        current.withdraw(7000);
        current.displayBalance();
    }
}
