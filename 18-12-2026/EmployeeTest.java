
class Employee {

    int employeeId;
    String employeeName;

    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    protected double calculateSalary() {
        return 0;
    }
}

class PermanentEmployee extends Employee {

    double basicSalary;

    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    @Override
    protected double calculateSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee {

    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int workingDays, double dailyWage) {
        super(id, name);
        this.workingDays = workingDays;
        this.dailyWage = dailyWage;
    }

    @Override
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

public class EmployeeTest {

    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee(101, "Arun", 30000);
        System.out.println("Employee: " + e.employeeName);
        System.out.println("Salary: Rs." + e.calculateSalary());

        e = new ContractEmployee(102, "Bala", 20, 800);
        System.out.println("Employee: " + e.employeeName);
        System.out.println("Salary: Rs." + e.calculateSalary());

        e = new Intern(103, "Charan");
        System.out.println("Employee: " + e.employeeName);
        System.out.println("Salary: Rs." + e.calculateSalary());
    }
}
