
class Employee {

    static int nextId = 1001;
    static int count = 0;

    int id;
    String name;
    double salary;

    Employee(String name, double salary) {
        this.id = nextId++;
        this.name = name;
        this.salary = salary;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    static void displayCount() {
        System.out.println("Total Employees: " + count);
    }
}

public class EmployeeTest {
    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Bala", 30000);
        Employee e3 = new Employee("Charan", 35000);
        Employee e4 = new Employee("David", 40000);
        Employee e5 = new Employee("Ezhil", 45000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.displayCount();
    }
}
