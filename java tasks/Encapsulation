import java.util.Scanner;

class Employee {

    int id;
    String name;
    int salary;
    int bonus;

    void acceptDetails() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Employee ID:");
        id = sc.nextInt();

        System.out.println("Enter Employee Name:");
        name = sc.next();

        System.out.println("Enter Basic Salary:");
        salary = sc.nextInt();

        System.out.println("Enter Bonus:");
        bonus = sc.nextInt();
    }

    int calculateSalary() {
        return salary + bonus;
    }

    void displayDetails() {

        if(salary >= 0 && bonus >= 0) {
            System.out.println("Employee ID: " + id);
            System.out.println("Employee Name: " + name);
            System.out.println("Basic Salary: " + salary);
            System.out.println("Bonus: " + bonus);
            System.out.println("Total Salary: " + calculateSalary());
        }
        else {
            System.out.println("Invalid Salary");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e = new Employee();

        e.acceptDetails();
        e.displayDetails();
    }
}
