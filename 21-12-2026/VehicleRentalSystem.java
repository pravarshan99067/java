
abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRental(int days);
}

class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    double calculateRental(int days) {
        return rentalRate * days * 1.5;
    }
}

class Bike extends Vehicle {

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    double calculateRental(int days) {
        return rentalRate * days;
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {

        Car car = new Car("TN37AB1234", 1000);
        Bike bike = new Bike("TN38CD5678", 500);

        System.out.println("Car Registration: " + car.registrationNumber);
        System.out.println("Car Rental: " + car.calculateRental(3));

        System.out.println();

        System.out.println("Bike Registration: " + bike.registrationNumber);
        System.out.println("Bike Rental: " + bike.calculateRental(3));
    }
}
