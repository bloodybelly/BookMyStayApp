public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== BookMyStay Hotel System v1.0 =====");

        // Room objects
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Centralized inventory
        RoomInventory inventory = new RoomInventory();

        System.out.println("\n--- Room Details ---\n");

        singleRoom.displayRoomDetails();
        System.out.println("Available: " + inventory.getAvailability("Single Room"));

        System.out.println();

        doubleRoom.displayRoomDetails();
        System.out.println("Available: " + inventory.getAvailability("Double Room"));

        System.out.println();

        suiteRoom.displayRoomDetails();
        System.out.println("Available: " + inventory.getAvailability("Suite Room"));

        // Display full inventory
        inventory.displayInventory();
    }
}