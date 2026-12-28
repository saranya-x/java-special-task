import java.util.Scanner;
public class Delivery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Delivery Distance: ");
        int distance = sc.nextInt();
        int charge = 0;
        if (distance <= 3) {
            charge = distance * 20;
        }
        else if (distance <= 7) {
            charge = (3 * 20) + (distance - 3) * 15;
        }
        else {
            charge = (3 * 20) + (4 * 15) + (distance - 7) * 10;
        }
        System.out.println("Delivery Charge: " + charge);
        sc.close();
    }
}
