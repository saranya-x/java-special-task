import java.util.Scanner;
class Student {
    private int rollNumber;
    private String studentName;
    private int marks;

    Student(int roll, String name, int mark) {
        rollNumber = roll;
        studentName = name;
        marks = mark;
    }

    void displayResult() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);

        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 50) {
            System.out.println("Grade: C");
        } else if (marks >= 0) {
            System.out.println("Grade: Fail");
        } else {
            System.out.println("Invalid Marks");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int roll = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int marks = sc.nextInt();

        if (marks >= 0 && marks <= 100) {
            Student s = new Student(roll, name, marks);
            s.displayResult();
        } else {
            System.out.println("Invalid Marks");
        }
    }
}
