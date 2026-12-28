
import java.util.Scanner;

class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    BankAccount(int no, String name, double bal) {
        accountNumber = no;
        accountHolderName = name;
        balance = bal;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Successful");
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    double getBalance() {
        return balance;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Final Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int no = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double bal = sc.nextDouble();
        double dep = sc.nextDouble();
        double wd = sc.nextDouble();

        if (bal >= 0) {
            BankAccount b = new BankAccount(no, name, bal);
            b.deposit(dep);
            b.withdraw(wd);
            b.displayDetails();
        } else {
            System.out.println("Invalid Initial Balance");
        }
    }
}
