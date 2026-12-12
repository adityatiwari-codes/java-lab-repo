import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private final boolean[] seats;

    public Reservation(int totalSeats) {
        this.seats = new boolean[totalSeats + 1]; // 1-based indexing
    }

    public void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo >= seats.length) {
            throw new IllegalArgumentException(
                    "Invalid seat number: " + seatNo + ". Valid range is 1 to " + (seats.length - 1) + ".");
        }
        if (seats[seatNo]) {
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked!");
        }
        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " reserved successfully.");
    }
}

public class Q05_RailwayReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation reservation = new Reservation(5);

        System.out.print("Enter number of booking attempts: ");
        int attempts = sc.nextInt();

        for (int i = 1; i <= attempts; i++) {
            System.out.print("\nAttempt " + i + " - Enter seat number (1-5): ");
            boolean success = false;
            try {
                int seatNo = sc.nextInt();
                reservation.reserveSeat(seatNo);
                success = true;
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Custom Exception: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid Seat Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Input Error: Please enter a valid integer seat number.");
                sc.next(); // consume invalid token
            } finally {
                System.out.println("Transaction status: " + (success ? "COMPLETED" : "FAILED"));
            }
        }

        sc.close();
    }
}
