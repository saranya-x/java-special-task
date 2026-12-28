import java.util.Scanner;
public class Meter{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int number = sc.nextInt();
        int temp = number;
        int count = 0;
        int sum = 0;
        int n = number;
        while (n > 0) {
            count++;
            n = n / 10;
        }
        if (number == 0) {
            count = 1;
        }
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + (int)Math.pow(digit, count);
            temp = temp / 10;
        }
        if (sum == number) {
            System.out.println(number + " is an Armstrong Number");
        }
        else {
            System.out.println(number + " is Not an Armstrong Number");
        }
        sc.close();
    }
}
