public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== BookMyStay Hotel System v1.0 =====");

        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        int singleAvailable = 5;
        int doubleAvailable = 3;
        int suiteAvailable = 2;

        System.out.println("\nRoom Details\n");

        singleRoom.displayRoomDetails();
        System.out.println("Available: " + singleAvailable);

        System.out.println();

        doubleRoom.displayRoomDetails();
        System.out.println("Available: " + doubleAvailable);

        System.out.println();

        suiteRoom.displayRoomDetails();
        System.out.println("Available: " + suiteAvailable);
    }
}