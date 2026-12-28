import java.util.ArrayList;
import java.util.Scanner;
public class Task18ContactManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> contacts = new ArrayList<>();
        System.out.print("Enter Number of Contacts: ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Contact Names:");
        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            contacts.add(name);
        }
        String search = sc.nextLine();
        if (contacts.contains(search)) {
            System.out.println("Contact Found: " + search);
        } else {
            System.out.println("Contact Not Found: " + search);
        }
        String oldName = sc.nextLine();
        String newName = sc.nextLine();
        if (contacts.contains(oldName)) {
            int index = contacts.indexOf(oldName);
            contacts.set(index, newName);
            System.out.println("Contact Updated Successfully");
        } else {
            System.out.println("Contact Not Found");
        }
        String deleteName = sc.nextLine();
        if (contacts.remove(deleteName)) {
            System.out.println("Contact Deleted Successfully");
        } else {
            System.out.println("Contact Not Found");
        }
        System.out.println("Final Contacts: " + contacts);
        sc.close();
    }
}
