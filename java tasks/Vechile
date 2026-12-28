import java.util.Scanner;
class Vehicle {
    String vehicleNumber;
    String vehicleName;
    double rentalPrice;

    Vehicle(String no, String name, double price) {
        vehicleNumber = no;
        vehicleName = name;
        rentalPrice = price;
    }

    double calculateRent(int days) {
        return 0;
    }
}

class Car extends Vehicle {
    Car(String no, String name, double price) {
        super(no, name, price);
    }

    double calculateRent(int days) {
        double amount = rentalPrice * days;
        double total = amount + (amount * 10 / 100);
        return total;
    }
}

class Bike extends Vehicle {
    Bike(String no, String name, double price) {
        super(no, name, price);
    }

    double calculateRent(int days) {
        double amount = rentalPrice * days;
        double total = amount + (amount * 5 / 100);
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        String no = sc.nextLine();
        String name = sc.nextLine();
        double price = sc.nextDouble();
        int days = sc.nextInt();

        if (type.equalsIgnoreCase("Car")) {
            Car c = new Car(no, name, price);

            System.out.println("Vehicle Type: Car");
            System.out.println("Vehicle Number: " + no);
            System.out.println("Vehicle Name: " + name);
            System.out.println("Total Rent: " + c.calculateRent(days));

        } else if (type.equalsIgnoreCase("Bike")) {
            Bike b = new Bike(no, name, price);

            System.out.println("Vehicle Type: Bike");
            System.out.println("Vehicle Number: " + no);
            System.out.println("Vehicle Name: " + name);
            System.out.println("Total Rent: " + b.calculateRent(days));

        } else {
            System.out.println("Invalid Vehicle Type");
        }
    }
}
