
import java.util.Scanner;

class Employee {
    int employeeId;
    String employeeName;
    double basicSalary;

    Employee(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        basicSalary = salary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {
    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }

    double calculateSalary() {
        return basicSalary + (basicSalary * 20 / 100);
    }
}

class Manager extends Employee {
    Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    double calculateSalary() {
        return basicSalary + (basicSalary * 40 / 100);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double salary = sc.nextDouble();

        if (salary >= 0) {
            Employee e;

            if (type.equalsIgnoreCase("Developer")) {
                e = new Developer(id, name, salary);

                System.out.println("Employee Name: " + name);
                System.out.println("Role: Developer");
                System.out.println("Total Salary: " + e.calculateSalary());

            } else if (type.equalsIgnoreCase("Manager")) {
                e = new Manager(id, name, salary);

                System.out.println("Employee Name: " + name);
                System.out.println("Role: Manager");
                System.out.println("Total Salary: " + e.calculateSalary());

            } else {
                System.out.println("Invalid Employee Type");
            }

        } else {
            System.out.println("Invalid Salary");
        }
    }
}
