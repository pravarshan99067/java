
class BankAccount {

    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public double withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return balance;
        }

        System.out.println("Withdrawal rejected");
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance - 5000) {
            balance -= amount;
            return balance;
        }

        System.out.println("Minimum balance of Rs.5000 must be maintained");
        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 50000) {
            balance -= amount;
            return balance;
        }

        System.out.println("Overdraft limit exceeded");
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance -= amount;
            return balance;
        }

        System.out.println("Withdrawal limit exceeded");
        return balance;
    }
}

public class BankAccountTest {

    public static void main(String[] args) {

        BankAccount account;

        account = new SavingsAccount(101, 10000);
        System.out.println("Savings Balance: " + account.withdraw(4000));

        account = new CurrentAccount(102, 10000);
        System.out.println("Current Balance: " + account.withdraw(30000));

        account = new SeniorCitizenAccount(103, 10000);
        System.out.println("Senior Citizen Balance: " + account.withdraw(12000));
    }
}
