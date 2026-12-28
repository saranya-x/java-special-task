import java.util.ArrayList;
import java.util.Scanner;
class Patient {
    private int patientId;
    private String patientName;
    private int age;
    Patient(int id, String name, int age) {
        this.patientId = id;
        this.patientName = name;
        this.age = age;
    }
    public int getPatientId() {
        return patientId;
    }
    public String getPatientName() {
        return patientName;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void display() {
        System.out.println(patientId + " " + patientName + " " + age);
    }
}
public class Task20HOSPITALPATIENT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> patients = new ArrayList<>();
        System.out.print("Enter Number of Patients: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter Patient " + (i + 1) + " Details:");
            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();
            System.out.print("Enter Patient Name: ");
            String name = sc.next();
            System.out.print("Enter Patient Age: ");
            int age = sc.nextInt();
            Patient p = new Patient(id, name, age);
            patients.add(p);
        }
        System.out.print("Enter Patient ID to Search: ");
        int searchId = sc.nextInt();
        boolean found = false;
        for (Patient p : patients) {
            if (p.getPatientId() == searchId) {
                System.out.println("Patient Found: " +
                    p.getPatientId() + " " +
                    p.getPatientName() + " " +
                    p.getAge());
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Patient Not Found: " + searchId);
        }
        System.out.print("Enter Patient ID to Update Age: ");
        int updateId = sc.nextInt();
        System.out.print("Enter New Age: ");
        int newAge = sc.nextInt();
        found = false;
        for (Patient p : patients) {
            if (p.getPatientId() == updateId) {
                p.setAge(newAge);
                System.out.println("Patient Age Updated Successfully");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Patient Not Found: " + updateId);
        }
        System.out.print("Enter Patient ID to Remove: ");
        int removeId = sc.nextInt();
        found = false;
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getPatientId() == removeId) {
                patients.remove(i);
                System.out.println("Patient Removed Successfully");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Patient Not Found: " + removeId);
        }
        System.out.println("\nFinal Patient List:");
        for (Patient p : patients) {
            p.display();
        }
        sc.close();
    }
}
