import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class PlacementStudent {
    private String usn;
    private String name;
    private String branch;
    private double cgpa;

    public PlacementStudent(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String getUsn() {
        return usn;
    }

    @Override
    public String toString() {
        return String.format("USN: %-12s | Name: %-15s | Branch: %-5s | CGPA: %.2f",
                usn, name, branch, cgpa);
    }
}

public class Q12b_PlacementDemo {
    public static void main(String[] args) {
        ArrayList<PlacementStudent> studentList = new ArrayList<>();
        HashMap<String, PlacementStudent> studentMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- College Placement Registration System ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student by USN");
            System.out.println("4. Display All Registered Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine().trim();
                    if (studentMap.containsKey(usn)) {
                        System.out.println("Student with USN " + usn + " is already registered.");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine().trim();
                    System.out.print("Enter CGPA: ");
                    double cgpa = Double.parseDouble(sc.nextLine().trim());

                    PlacementStudent s = new PlacementStudent(usn, name, branch, cgpa);
                    studentList.add(s);
                    studentMap.put(usn, s);
                    System.out.println("Registered successfully: " + s);
                }
                case 2 -> {
                    System.out.print("Enter USN to search: ");
                    String usn = sc.nextLine().trim();
                    PlacementStudent found = studentMap.get(usn);
                    if (found != null) {
                        System.out.println("Student Found -> " + found);
                    } else {
                        System.out.println("No student found with USN " + usn + ".");
                    }
                }
                case 3 -> {
                    System.out.print("Enter USN to remove: ");
                    String usn = sc.nextLine().trim();
                    PlacementStudent removed = studentMap.remove(usn);
                    if (removed != null) {
                        studentList.remove(removed);
                        System.out.println("Removed student: " + removed);
                    } else {
                        System.out.println("No student found with USN " + usn + ".");
                    }
                }
                case 4 -> {
                    if (studentList.isEmpty()) {
                        System.out.println("No students registered.");
                    } else {
                        System.out.println("\nRegistered Students (via Iterator):");
                        Iterator<PlacementStudent> it = studentList.iterator();
                        while (it.hasNext()) {
                            System.out.println(it.next());
                        }
                    }
                }
                case 5 -> {
                    System.out.println("Exiting Placement Registration System.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
