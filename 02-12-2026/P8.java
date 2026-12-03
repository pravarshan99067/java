
class P8{

    // 1. NEFT Transfer
    P8(long accNo, double amount) {
        System.out.println("NEFT Transfer");
        System.out.println("Account Number: " + accNo);
        System.out.println("Amount: " + amount);
        System.out.println("Transaction Fee: 0");
    }

    // 2. UPI Transfer
    P8(String upiId, double amount) {
        System.out.println("UPI Transfer");

        if (amount > 100000) {
            System.out.println("Transfer Rejected");
        } else {
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: " + amount);
            System.out.println("Transfer Successful");
        }
    }

    // 3. IMPS / NEFT Transfer
    P8(long accNo, double amount, boolean isImmediate) {
        if (isImmediate == true) {
            double fee = 5 + (5 * 18 / 100.0);

            System.out.println("IMPS Transfer");
            System.out.println("Account Number: " + accNo);
            System.out.println("Amount: " + amount);
            System.out.println("Extra Fee: " + fee);
            System.out.println("Total Amount: " + (amount + fee));
        } else {
            new P8(accNo, amount);
        }
    }

    // 4. Mobile Transfer
    P8(String mobile, int amount) {
        System.out.println("Mobile Transfer");
        System.out.println("Mobile Number: " + mobile);
        System.out.println("Amount: " + amount);
        System.out.println("Transfer Successful");
    }

    public static void main(String[] args) {

        P8 f1 = new P8(123456L, 5000.0);

        System.out.println();

        P8 f2 = new P8("abc@upi", 50000.0);

        System.out.println();

        P8 f3 = new P8  (123456L, 10000.0, true);

        System.out.println();

        P8 f4 = new P8(123456L, 2000.0, false);

        System.out.println();

        P8 f5 = new P8("9876543210", 3000);
    }
}
