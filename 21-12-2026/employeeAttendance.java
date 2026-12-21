
abstract class Employee {
    final String attendancePolicyCode;
    String employeeName;
    int presentDays;
    int absentDays;

    Employee(String attendancePolicyCode, String employeeName) {
        this.attendancePolicyCode = attendancePolicyCode;
        this.employeeName = employeeName;
    }

    void recordAttendance(int presentDays, int absentDays) {
        this.presentDays = presentDays;
        this.absentDays = absentDays;
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Policy Code: " + attendancePolicyCode);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Salary Deduction: " + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {
    double dailySalary;

    PermanentEmployee(String code, String name, double dailySalary) {
        super(code, name);
        this.dailySalary = dailySalary;
    }

    double calculateDeduction() {
        return dailySalary * absentDays;
    }
}

class ContractEmployee extends Employee {
    double dailyRate;

    ContractEmployee(String code, String name, double dailyRate) {
        super(code, name);
        this.dailyRate = dailyRate;
    }

    double calculateDeduction() {
        return dailyRate * absentDays * 1.5;
    }
}

public class employeeAttendance {
    public static void main(String[] args) {

        PermanentEmployee p = new PermanentEmployee("AP101", "Arun", 1000);
        ContractEmployee c = new ContractEmployee("AP102", "Kumar", 800);

        p.recordAttendance(25, 5);
        c.recordAttendance(27, 3);

        System.out.println("PERMANENT EMPLOYEE REPORT");
        p.generateReport();

        System.out.println();

        System.out.println("CONTRACT EMPLOYEE REPORT");
        c.generateReport();
    }
}
