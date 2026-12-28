import java.util.ArrayList;
import java.util.Scanner;
public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> attendance = new ArrayList<>();
        System.out.print("Enter Number of Students: ");
        int n = sc.nextInt();
        System.out.println("Enter Student Roll Numbers:");
        for (int i = 0; i < n; i++) {
            int roll = sc.nextInt();
            attendance.add(roll);
        }
        int newRoll = sc.nextInt();
        attendance.add(newRoll);
        System.out.println("Student Added: " + newRoll);
        int removeRoll = sc.nextInt();
        if (attendance.remove(Integer.valueOf(removeRoll))) {
            System.out.println("Student Removed: " + removeRoll);
        } else {
            System.out.println("Student Not Found: " + removeRoll);
        }
        int searchRoll = sc.nextInt();
        if (attendance.contains(searchRoll)) {
            System.out.println("Student " + searchRoll + " is Present");
        } else {
            System.out.println("Student " + searchRoll + " is Absent");
        }
        System.out.println("Final Attendance: " + attendance);
        sc.close();
    }
}
