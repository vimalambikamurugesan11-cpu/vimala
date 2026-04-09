abstract class Employee {
    String name;
    int id;

    // Constructor
    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Abstract method
    abstract double calculateSalary();

    // Method to display basic details
    void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
    }
}

// Subclass 1: FullTimeEmployee
class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    // Implement abstract method
    double calculateSalary() {
        return monthlySalary;
    }
}

// Subclass 2: PartTimeEmployee
class PartTimeEmployee extends Employee {
    int hoursWorked;
    double ratePerHour;

    PartTimeEmployee(String name, int id, int hoursWorked, double ratePerHour) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }

    // Implement abstract method
    double calculateSalary() {
        return hoursWorked * ratePerHour;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Full-time employee
        Employee e1 = new FullTimeEmployee("Divya", 101, 50000);
        e1.displayDetails();
        System.out.println("Salary: " + e1.calculateSalary());
        System.out.println("-----------------------");

        // Part-time employee
        Employee e2 = new PartTimeEmployee("Arun", 102, 5, 500);
        e2.displayDetails();
        System.out.println("Salary: " + e2.calculateSalary());
    }
}