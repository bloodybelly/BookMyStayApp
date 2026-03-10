import java.util.ArrayList;
import java.util.List;

public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== BookMyStay Hotel System v1.0 =====");

        // Create room objects
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Store rooms in a list
        List<Room> rooms = new ArrayList<>();
        rooms.add(singleRoom);
        rooms.add(doubleRoom);
        rooms.add(suiteRoom);

        // Initialize inventory
        RoomInventory inventory = new RoomInventory();

        // Search service
        RoomSearchService searchService = new RoomSearchService();

        // Guest searches for rooms
        searchService.searchAvailableRooms(inventory, rooms);

        System.out.println("\nSearch completed. System state unchanged.");
    }
}