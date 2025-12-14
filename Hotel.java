import java.util.*;

public class Hotel {
    ArrayList<Room> rooms = new ArrayList<>();

    public Hotel() {
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Deluxe", 2500));
        rooms.add(new Room(103, "Suite", 4000));
    }

    public void showAvailableRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (r.isAvailable)
                System.out.println("Room " + r.roomNumber + " | " + r.category + " | ₹" + r.price);
        }
    }

    public void bookRoom(int roomNo, String name, int days) {
        for (Room r : rooms) {
            if (r.roomNumber == roomNo && r.isAvailable) {
                double total = r.price * days;
                r.isAvailable = false;

                Reservation res = new Reservation(roomNo, name, days, total);
                FileManager.save("bookings.txt", res.toString());

                System.out.println("Booking Successful!");
                System.out.println("Total Amount: ₹" + total);
                return;
            }
        }
        System.out.println("Room not available!");
    }

    public void cancelRoom(int roomNo) {
        for (Room r : rooms) {
            if (r.roomNumber == roomNo) {
                r.isAvailable = true;
                System.out.println("Reservation Cancelled for Room " + roomNo);
                return;
            }
        }
        System.out.println("Room not found!");
    }
}
