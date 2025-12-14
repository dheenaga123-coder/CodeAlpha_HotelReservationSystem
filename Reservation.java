public class Reservation {
    int roomNumber;
    String customerName;
    int days;
    double totalAmount;

    public Reservation(int roomNumber, String customerName, int days, double totalAmount) {
        this.roomNumber = roomNumber;
        this.customerName = customerName;
        this.days = days;
        this.totalAmount = totalAmount;
    }

    public String toString() {
        return roomNumber + "," + customerName + "," + days + "," + totalAmount;
    }
}

