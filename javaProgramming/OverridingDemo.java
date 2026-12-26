package javaProgramming;

// Parent class
class Employee {

    // Parent class method
    void displayDetails() {
        System.out.println("Employee works in the company");
    }
}

// Child class inherits Employee
class Manager extends Employee {

    // Method overriding: same method as parent class
    @Override
    void displayDetails() {

        // Calling parent class method
        super.displayDetails();

        // Child class method statement
        System.out.println("Manager manages the department");
    }
}

// Main class
public class OverridingDemo {

    public static void main(String[] args) {

        // Creating parent class object
        Employee e1 = new Employee();

        // Calling parent class method
        e1.displayDetails();

        System.out.println("======================");

        // Creating child class object
        Manager m1 = new Manager();

        // Calling overridden method
        m1.displayDetails();
    }
}