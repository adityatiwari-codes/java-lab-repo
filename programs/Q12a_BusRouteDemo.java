import java.util.LinkedList;
import java.util.Scanner;

public class Q12a_BusRouteDemo {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Bus Route Management System ---");
            System.out.println("1. Add stop at beginning");
            System.out.println("2. Add stop at end");
            System.out.println("3. Add stop at specified position (1-based)");
            System.out.println("4. Remove stop by name");
            System.out.println("5. Remove stop by position (1-based)");
            System.out.println("6. Search for a bus stop");
            System.out.println("7. Display complete route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter stop name: ");
                    String stop = sc.nextLine().trim();
                    route.addFirst(stop);
                    System.out.println("Added \"" + stop + "\" at the beginning.");
                }
                case 2 -> {
                    System.out.print("Enter stop name: ");
                    String stop = sc.nextLine().trim();
                    route.addLast(stop);
                    System.out.println("Added \"" + stop + "\" at the end.");
                }
                case 3 -> {
                    System.out.print("Enter stop name: ");
                    String stop = sc.nextLine().trim();
                    System.out.print("Enter position (1 to " + (route.size() + 1) + "): ");
                    int pos = Integer.parseInt(sc.nextLine().trim());
                    if (pos < 1 || pos > route.size() + 1) {
                        System.out.println("Invalid position!");
                    } else {
                        route.add(pos - 1, stop);
                        System.out.println("Added \"" + stop + "\" at position " + pos + ".");
                    }
                }
                case 4 -> {
                    System.out.print("Enter stop name to remove: ");
                    String stop = sc.nextLine().trim();
                    if (route.remove(stop)) {
                        System.out.println("Removed \"" + stop + "\" from the route.");
                    } else {
                        System.out.println("Bus stop \"" + stop + "\" not found.");
                    }
                }
                case 5 -> {
                    System.out.print("Enter position to remove (1 to " + route.size() + "): ");
                    int pos = Integer.parseInt(sc.nextLine().trim());
                    if (pos < 1 || pos > route.size()) {
                        System.out.println("Invalid position!");
                    } else {
                        String removed = route.remove(pos - 1);
                        System.out.println("Removed \"" + removed + "\" from position " + pos + ".");
                    }
                }
                case 6 -> {
                    System.out.print("Enter stop name to search: ");
                    String stop = sc.nextLine().trim();
                    int idx = route.indexOf(stop);
                    if (idx != -1) {
                        System.out.println("Bus stop \"" + stop + "\" found at position " + (idx + 1) + ".");
                    } else {
                        System.out.println("Bus stop \"" + stop + "\" not found.");
                    }
                }
                case 7 -> {
                    if (route.isEmpty()) {
                        System.out.println("Route is empty.");
                    } else {
                        System.out.println("Bus Route: " + String.join(" -> ", route));
                    }
                }
                case 8 -> {
                    System.out.println("Exiting Bus Route Management System.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
