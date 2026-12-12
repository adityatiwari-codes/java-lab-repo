import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class ExamStudent {
    private String usn;
    private String name;
    private Integer marks; // Wrapper class for autoboxing/unboxing
    private Result status;

    public ExamStudent(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks; // Autoboxing: int -> Integer
        evaluateResult();
    }

    private void evaluateResult() {
        int m = this.marks; // Unboxing: Integer -> int
        if (m == -1) {
            status = Result.ABSENT;
        } else if (m >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }

    public void display() {
        int unboxedMarks = marks; // Unboxing demonstration
        System.out.printf("USN: %-12s | Name: %-15s | Marks: %-6s | Status: %s%n",
                usn, name, (unboxedMarks == -1 ? "N/A" : String.valueOf(unboxedMarks)), status);
    }
}

public class Q10_ExamResultDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        ExamStudent[] students = new ExamStudent[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.print("Enter USN: ");
            String usn = sc.nextLine().trim();
            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();
            System.out.print("Enter Marks (-1 if absent): ");
            int marks = Integer.parseInt(sc.nextLine().trim());

            students[i] = new ExamStudent(usn, name, marks);
        }

        System.out.println("\n--- Online Examination Results ---");
        for (ExamStudent s : students) {
            s.display();
        }

        sc.close();
    }
}
