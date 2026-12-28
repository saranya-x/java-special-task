
import java.util.Scanner;

class Payment {
    void processPayment(double amount) {
        if (amount >= 1 && amount <= 1000000) {
            System.out.println("Payment Processing");
        } else {
            System.out.println("Invalid Amount");
        }
    }
}

class UPIPayment extends Payment {
    void processPayment(double amount) {
        if (amount >= 1 && amount <= 1000000) {
            double charge = amount * 1 / 100;
            double total = amount + charge;

            System.out.println("Payment Method: UPI");
            System.out.println("Transaction Amount: " + amount);
            System.out.println("Additional Charge: " + charge);
            System.out.println("Final Amount: " + total);
        } else {
            System.out.println("Invalid Amount");
        }
    }
}

class CardPayment extends Payment {
    void processPayment(double amount) {
        if (amount >= 1 && amount <= 1000000) {
            double charge = amount * 2 / 100;
            double total = amount + charge;

            System.out.println("Payment Method: CARD");
            System.out.println("Transaction Amount: " + amount);
            System.out.println("Additional Charge: " + charge);
            System.out.println("Final Amount: " + total);
        } else {
            System.out.println("Invalid Amount");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        double amount = sc.nextDouble();

        Payment p;

        if (amount >= 1 && amount <= 1000000) {

            if (type.equalsIgnoreCase("UPI")) {
                p = new UPIPayment();
                p.processPayment(amount);

            } else if (type.equalsIgnoreCase("CARD")) {
                p = new CardPayment();
                p.processPayment(amount);

            } else {
                System.out.println("Invalid Payment Method");
            }

        } else {
            System.out.println("Invalid Amount");
        }
    }
}
