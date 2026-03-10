import java.util.ArrayList;
import java.util.List;

public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== BookMyStay Hotel System v1.0 =====");

        // Room objects
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        List<Room> rooms = new ArrayList<>();
        rooms.add(singleRoom);
        rooms.add(doubleRoom);
        rooms.add(suiteRoom);

        // Inventory
        RoomInventory inventory = new RoomInventory();

        // Search service
        RoomSearchService searchService = new RoomSearchService();
        searchService.searchAvailableRooms(inventory, rooms);

        // Booking queue
        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Guest booking requests
        Reservation r1 = new Reservation("Isai", "Single Room");
        Reservation r2 = new Reservation("Chris", "Double Room");
        Reservation r3 = new Reservation("Arun", "Suite Room");

        bookingQueue.addReservation(r1);
        bookingQueue.addReservation(r2);
        bookingQueue.addReservation(r3);

        // Display queued requests
        bookingQueue.displayQueue();

        System.out.println("\nRequests stored in FIFO order. No rooms allocated yet.");
    }
}