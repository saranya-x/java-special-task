import java.util.Scanner;

public class recursion {

    static int calculateTotalPayment(int payment, int months) {

        if(months == 0) {
            return 0;
        }
        else {
            return payment + calculateTotalPayment(payment, months - 1);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter monthly payment:");
        int payment = sc.nextInt();

        System.out.println("Enter number of months:");
        int months = sc.nextInt();

        int total = calculateTotalPayment(payment, months);

        if(total >= 0) {
            System.out.println("Total Payment: " + total);
        }

        sc.close();
    }
}
