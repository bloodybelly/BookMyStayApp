import java.util.List;

/**
 * Service responsible for searching available rooms.
 * This service performs read-only operations on inventory.
 */
public class RoomSearchService {

    public void searchAvailableRooms(RoomInventory inventory, List<Room> rooms) {

        System.out.println("\n===== Available Rooms =====\n");

        for (Room room : rooms) {

            int availability = inventory.getAvailability(room.roomType);

            if (availability > 0) {
                room.displayRoomDetails();
                System.out.println("Available Rooms: " + availability);
                System.out.println();
            }
        }
    }
}