package HotelSystem;

// booking class
public class Booking implements Payable {

    // customer who booked the room
    Customer customer;

    // room that was booked
    Room room;

    // number of days staying
    int days;

    // constructor for booking
    public Booking(Customer c, Room r, int days) {
        // saving customer
        this.customer = c;

        // saving room
        this.room = r;

        // saving number of days
        this.days = days;
    }

    // calculating bill for booking
    @Override
    public double calculateBill() {
        // price = days * room price
        return days * room.price;
    }
}