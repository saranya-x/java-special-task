import java.util.Scanner;

public class Deliver{

    static int calculateDeliveryCharge(int distance) {

        int fee = 0;

        if(distance <= 3) {
            fee = distance * 20;
            System.out.println("Delivery Charge: " + fee);
        }
        else if(distance <= 7) {
            fee = 60 + (distance - 3) * 15;
            System.out.println("Delivery Charge: " + fee);
        }
        else {
            fee = 120 + (distance - 7) * 10;
            System.out.println("Delivery Charge: " + fee);
        }

        return fee;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter distance:");
        int distance = sc.nextInt();

        calculateDeliveryCharge(distance);

        sc.close();
    }
}
