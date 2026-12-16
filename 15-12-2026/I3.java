
class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle default constructor");
        registrationNumber = "Not Assigned";
        brand = "Unknown";
        rentPerDay = 0;
    }

    Vehicle(String r, String b, double rent) {
        System.out.println("Vehicle parameterized constructor");
        registrationNumber = r;
        brand = b;
        rentPerDay = rent;
    }

    Vehicle(Vehicle v) {
        System.out.println("Vehicle copy constructor");
        registrationNumber = v.registrationNumber;
        brand = v.brand;
        rentPerDay = v.rentPerDay;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car default constructor");
        seats = 0;
        ac = false;
    }

    Car(String r, String b, double rent, int s, boolean a) {
        super(r, b, rent);
        System.out.println("Car parameterized constructor");
        seats = s;
        ac = a;
    }

    Car(Car c) {
        super(c);
        System.out.println("Car copy constructor");
        seats = c.seats;
        ac = c.ac;
    }

    double calculateRent(int n) {
        double total = rentPerDay * n;

        if (ac) {
            total = total + (total * 10 / 100);
        }

        return total;
    }

    void display(int days) {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent per day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(days));
    }
}

public class I3 {
    public static void main(String[] args) {
        Car c1 = new Car();

        Car c2 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        Car c3 = new Car(c2);

        c2.display(3);
    }
}
