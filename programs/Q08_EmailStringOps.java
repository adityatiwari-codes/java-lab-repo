import java.util.Scanner;

public class Q08_EmailStringOps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student email address (may include leading/trailing spaces): ");
        String rawEmail = sc.nextLine();

        // 9. Trim leading/trailing spaces
        String trimmedEmail = rawEmail.trim();
        System.out.println("\n1. Trimmed Email          : \"" + trimmedEmail + "\"");

        // 1. Length of email address
        System.out.println("2. Length of Email        : " + trimmedEmail.length());

        // 2 & 3. Extract username and domain
        int atIndex = trimmedEmail.indexOf('@');
        if (atIndex != -1) {
            String username = trimmedEmail.substring(0, atIndex);
            String domain = trimmedEmail.substring(atIndex + 1);
            System.out.println("3. Username               : " + username);
            System.out.println("4. Domain Name            : " + domain);
            System.out.println("   Valid BMSCE Domain?    : " +
                    (domain.equalsIgnoreCase("bmsce.ac.in")
                            ? "Yes, belongs to bmsce.ac.in"
                            : "No, does not belong to bmsce.ac.in"));
        } else {
            System.out.println("Invalid email format (missing '@').");
        }

        // 4. Convert to lowercase
        String lowerEmail = trimmedEmail.toLowerCase();
        System.out.println("5. Lowercase Email        : " + lowerEmail);

        // 5. Check prefix
        System.out.print("\nEnter prefix to check (e.g., registration number): ");
        String prefix = sc.nextLine().trim();
        System.out.println("6. Starts with \"" + prefix + "\"? : " +
                (lowerEmail.startsWith(prefix.toLowerCase()) ? "Yes" : "No"));

        // 6. Check endsWith valid domain
        System.out.println("7. Ends with \"bmsce.ac.in\"? : " + lowerEmail.endsWith("bmsce.ac.in"));

        // 7. Replace domain
        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("8. Updated Email          : " + updatedEmail);

        // 8. Check contains substring
        System.out.print("\nEnter sequence to search (e.g., cse or 2025): ");
        String seq = sc.nextLine().trim();
        System.out.println("9. Contains \"" + seq + "\"?       : " + lowerEmail.contains(seq.toLowerCase()));

        // 10. Compare two email addresses ignoring case
        System.out.print("\nEnter second email address to compare: ");
        String secondEmail = sc.nextLine().trim();
        System.out.println("10. Emails identical (ignoring case)? : " +
                (trimmedEmail.equalsIgnoreCase(secondEmail) ? "Yes, identical" : "No, different"));

        sc.close();
    }
}
