import java.util.Scanner;

public class Wallet {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of transactions:");
        int n = sc.nextInt();

        int deposit = 0;
        int withdrawal = 0;

        for(int i = 0; i < n; i++) {

            int amount = sc.nextInt();

            if(amount > 0) {
                deposit = deposit + amount;
            }
            else {
                withdrawal = withdrawal + (-amount);
            }
        }

        int net = deposit - withdrawal;

        if(deposit >= 0) {
            System.out.println("Total Deposits: " + deposit);
            System.out.println("Total Withdrawals: " + withdrawal);
            System.out.println("Net Amount: " + net);
        }

        sc.close();
    }
}
