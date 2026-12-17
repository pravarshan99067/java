
class Vehicle {

    String registrationNo;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(String registrationNo, String vehicleType) {
        this.registrationNo = registrationNo;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNo);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    static void displayCount() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }
}

public class VehicleTest {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD4567", "Bike");
        Vehicle v3 = new Vehicle("TN03EF7890", "Car");
        Vehicle v4 = new Vehicle("TN04GH1234", "Bike");
        Vehicle v5 = new Vehicle("TN05IJ5678", "Bus");

        v1.display();
        v2.display();
        v3.display();
        v4.display();
        v5.display();

        Vehicle.displayCount();

        System.out.println();

        System.out.println("V1 and V3 Same Category: " +
                Vehicle.compareCategory(v1, v3));

        System.out.println("V1 and V2 Same Category: " +
                Vehicle.compareCategory(v1, v2));
    }
}
