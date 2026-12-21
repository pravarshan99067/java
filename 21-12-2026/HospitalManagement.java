
abstract class Patient {
    final int patientId;
    String patientName;

    Patient(int patientId, String patientName) {
        this.patientId = patientId;
        this.patientName = patientName;
    }

    abstract double calculateCharge();

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
    }
}

class Inpatient extends Patient {
    double dailyCharge;
    int days;

    Inpatient(int patientId, String patientName, double dailyCharge, int days) {
        super(patientId, patientName);
        this.dailyCharge = dailyCharge;
        this.days = days;
    }

    double calculateCharge() {
        return dailyCharge * days;
    }
}

class Outpatient extends Patient {
    double consultationFee;
    double treatmentFee;

    Outpatient(int patientId, String patientName, double consultationFee, double treatmentFee) {
        super(patientId, patientName);
        this.consultationFee = consultationFee;
        this.treatmentFee = treatmentFee;
    }

    double calculateCharge() {
        return consultationFee + treatmentFee;
    }
}

public class HospitalManagement {
    public static void main(String[] args) {

        Inpatient p1 = new Inpatient(101, "Arun", 2000, 3);

        Outpatient p2 = new Outpatient(102, "Kumar", 500, 1000);

        System.out.println("INPATIENT RECORD");
        p1.displayRecord();
        System.out.println("Treatment Charge: " + p1.calculateCharge());

        System.out.println();

        System.out.println("OUTPATIENT RECORD");
        p2.displayRecord();
        System.out.println("Treatment Charge: " + p2.calculateCharge());
    }
}
