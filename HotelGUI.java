import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HotelGUI extends JFrame implements ActionListener {

    Hotel hotel = new Hotel();

    JTextArea display;
    JTextField roomField, nameField, daysField;

    JButton viewBtn, bookBtn, cancelBtn;

    public HotelGUI() {
        setTitle("Hotel Reservation System");
        setSize(450, 500);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        display = new JTextArea(15, 35);
        display.setEditable(false);

        viewBtn = new JButton("View Rooms");
        bookBtn = new JButton("Book Room");
        cancelBtn = new JButton("Cancel Booking");

        roomField = new JTextField(10);
        nameField = new JTextField(10);
        daysField = new JTextField(10);

        add(new JLabel("Room No:"));
        add(roomField);
        add(new JLabel("Name:"));
        add(nameField);
        add(new JLabel("Days:"));
        add(daysField);

        add(viewBtn);
        add(bookBtn);
        add(cancelBtn);
        add(new JScrollPane(display));

        viewBtn.addActionListener(this);
        bookBtn.addActionListener(this);
        cancelBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == viewBtn) {
            display.setText("Available Rooms:\n");
            for (Room r : hotel.rooms) {
                if (r.isAvailable) {
                    display.append(
                        "Room " + r.roomNumber + 
                        " | " + r.category + 
                        " | ₹" + r.price + "\n"
                    );
                }
            }
        }

        if (e.getSource() == bookBtn) {
            int roomNo = Integer.parseInt(roomField.getText());
            String name = nameField.getText();
            int days = Integer.parseInt(daysField.getText());

            JOptionPane.showMessageDialog(this, "Payment Successful!");

            hotel.bookRoom(roomNo, name, days);
            display.setText("Room Booked Successfully!");
        }

        if (e.getSource() == cancelBtn) {
            int roomNo = Integer.parseInt(roomField.getText());
            hotel.cancelRoom(roomNo);
            display.setText("Booking Cancelled!");
        }
    }

    public static void main(String[] args) {
        new HotelGUI();
    }
}
