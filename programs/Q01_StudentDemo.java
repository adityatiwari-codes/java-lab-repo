import java.util.Scanner;

class Student {
    private String usn;
    private String name;

    public void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine().trim();
        System.out.print("Enter Name: ");
        name = sc.nextLine().trim();
    }

    public void displayDetails() {
        System.out.println("USN  : " + usn);
        System.out.println("Name : " + name);
    }
}

public class Q01_StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            students[i] = new Student();
            students[i].acceptDetails(sc);
        }

        System.out.println("\n--- Student Details ---");
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            students[i].displayDetails();
        }

        sc.close();
    }
}
