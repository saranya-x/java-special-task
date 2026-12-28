import java.util.Scanner;
public class Task3ATMWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Balance: ");
        int balance = sc.nextInt();
        System.out.print("Enter Withdrawal Amount: ");
        int amount = sc.nextInt();
        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount");
        }
        else if (amount % 100 != 0) {
            System.out.println("Amount Must Be Divisible By 100");
        }
        else if (amount > balance) {
            System.out.println("Insufficient Balance");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }
        sc.close();
    }
}
