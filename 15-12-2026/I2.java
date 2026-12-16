
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    // Parent class constructor
    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    // SavingsAccount constructor
    SavingsAccount(int accountNumber, String holderName,
                   double balance, double interestRate,
                   double minimumBalance) {

        super(accountNumber, holderName, balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Copy constructor
    SavingsAccount(BankAccount oldAccount,
                   double interestRate, double minimumBalance) {

        super(oldAccount.accountNumber,
              oldAccount.holderName,
              oldAccount.balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Withdrawal method
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal rejected");
        }
    }

    // Interest credit method
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest credited: " + interest);
    }

    // Display account details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class I2 {
    public static void main(String[] args) {

        // Existing bank account
        BankAccount oldAccount =
            new BankAccount(101, "Arun", 5000);

        // Create SavingsAccount by copying old account
        SavingsAccount savings =
            new SavingsAccount(oldAccount, 5, 1000);

        savings.display();

        System.out.println("\n--- Successful Withdrawal ---");
        savings.withdraw(2000);

        System.out.println("Balance: " + savings.balance);

        System.out.println("\n--- Rejected Withdrawal ---");
        savings.withdraw(2500);

        System.out.println("Balance: " + savings.balance);

        System.out.println("\n--- Interest Credit ---");
        savings.creditInterest();

        System.out.println("Final Balance: " + savings.balance);
    }
}
