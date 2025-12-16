package HotelSystem;

// room class that represents a hotel room
public class Room {

    // room number
    String roomNumber;

    // booking status (true if booked)
    boolean isBooked;

    // price per night
    double price;

    // room constructor
    public Room(String number, double price) {

        // saving room number
        this.roomNumber = number;

        // saving room price
        this.price = price;

        // marking room as not booked initially
        this.isBooked = false;
    }
}
