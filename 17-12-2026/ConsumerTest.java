
class Consumer {

    int consumerNo;
    int units;

    static double rate = 5.50;

    Consumer(int consumerNo, int units) {
        this.consumerNo = consumerNo;
        this.units = units;
    }

    double calculateBill() {
        return units * rate;
    }

    static void changeRate(double newRate) {
        rate = newRate;
    }

    static double calculateBillForUnits(int units) {
        return units * rate;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNo);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs." + calculateBill());
        System.out.println();
    }
}

public class ConsumerTest {
    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 150);

        System.out.println("Initial Rate: " + Consumer.rate);

        c1.display();
        c2.display();
        c3.display();

        Consumer.changeRate(6.50);

        System.out.println("Updated Rate: " + Consumer.rate);
        System.out.println();

        c1.display();
        c2.display();
        c3.display();

        System.out.println("Bill for 50 Units: Rs." +
                Consumer.calculateBillForUnits(50));
    }
}
