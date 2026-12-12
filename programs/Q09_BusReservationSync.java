class BusReservation {
    private boolean seatBooked = false;

    // Unsynchronized method - susceptible to race condition
    public void bookSeatUnsynchronized(String customerName) {
        if (!seatBooked) {
            System.out.println(customerName + " sees Seat #1 as AVAILABLE.");
            try {
                Thread.sleep(100); // simulate processing delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            seatBooked = true;
            System.out.println(customerName + " BOOKED Seat #1! (Unsynchronized)");
        } else {
            System.out.println(customerName + " could NOT book Seat #1 (already booked).");
        }
    }

    // Synchronized method - thread-safe access
    public synchronized void bookSeatSynchronized(String customerName) {
        if (!seatBooked) {
            System.out.println(customerName + " sees Seat #1 as AVAILABLE.");
            try {
                Thread.sleep(100); // simulate processing delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            seatBooked = true;
            System.out.println(customerName + " BOOKED Seat #1! (Synchronized)");
        } else {
            System.out.println(customerName + " could NOT book Seat #1 (already booked).");
        }
    }

    public void resetSeat() {
        seatBooked = false;
    }
}

public class Q09_BusReservationSync {
    public static void main(String[] args) throws InterruptedException {
        BusReservation bus = new BusReservation();

        System.out.println("=== WITHOUT Synchronization (Race Condition) ===");
        Thread t1 = new Thread(() -> bus.bookSeatUnsynchronized("Customer-1"));
        Thread t2 = new Thread(() -> bus.bookSeatUnsynchronized("Customer-2"));
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        bus.resetSeat();

        System.out.println("\n=== WITH Synchronization (Thread-Safe) ===");
        Thread t3 = new Thread(() -> bus.bookSeatSynchronized("Customer-1"));
        Thread t4 = new Thread(() -> bus.bookSeatSynchronized("Customer-2"));
        t3.start();
        t4.start();
        t3.join();
        t4.join();
    }
}
