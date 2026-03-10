import java.util.LinkedList;
import java.util.Queue;

/**
 * Manages incoming booking requests using FIFO queue.
 */
public class BookingRequestQueue {

    private Queue<Reservation> bookingQueue;

    public BookingRequestQueue() {
        bookingQueue = new LinkedList<>();
    }

    // Add booking request
    public void addReservation(Reservation reservation) {
        bookingQueue.add(reservation);
        System.out.println("Booking request added for " + reservation.getGuestName());
    }

    // Display all requests
    public void displayQueue() {
        System.out.println("\n===== Booking Request Queue =====");

        for (Reservation reservation : bookingQueue) {
            reservation.displayReservation();
        }
    }
}