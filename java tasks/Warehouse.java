import java.util.Scanner;

public class counter{

    static int calculateBoxes(int n) {

        if(n == 0) {
            return 0;
        }
        else {
            return n + calculateBoxes(n - 1);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of racks:");
        int n = sc.nextInt();

        int total = calculateBoxes(n);

        if(total >= 0) {
            System.out.println("Total Boxes: " + total);
        }

        sc.close();
    }
}
