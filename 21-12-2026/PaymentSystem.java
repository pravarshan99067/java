
abstract class Payment {
    final String transactionId;
    double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void validateTransaction() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Amount: " + amount);
        System.out.println("Transaction Validated");
    }

    abstract void processPayment();
}

class CreditCard extends Payment {

    CreditCard(String transactionId, double amount) {
        super(transactionId, amount);
    }

    void processPayment() {
        System.out.println("Processing Credit Card Payment");
        System.out.println("Credit Card Payment Successful");
    }
}

class UPI extends Payment {

    UPI(String transactionId, double amount) {
        super(transactionId, amount);
    }

    void processPayment() {
        System.out.println("Processing UPI Payment");
        System.out.println("UPI Payment Successful");
    }
}

class NetBanking extends Payment {

    NetBanking(String transactionId, double amount) {
        super(transactionId, amount);
    }

    void processPayment() {
        System.out.println("Processing Net Banking Payment");
        System.out.println("Net Banking Payment Successful");
    }
}

public class PaymentSystem {
    public static void main(String[] args) {

        CreditCard c = new CreditCard("TXN101", 5000);
        UPI u = new UPI("TXN102", 2500);
        NetBanking n = new NetBanking("TXN103", 7000);

        System.out.println("CREDIT CARD PAYMENT");
        c.validateTransaction();
        c.processPayment();

        System.out.println();

        System.out.println("UPI PAYMENT");
        u.validateTransaction();
        u.processPayment();

        System.out.println();

        System.out.println("NET BANKING PAYMENT");
        n.validateTransaction();
        n.processPayment();
    }
}
