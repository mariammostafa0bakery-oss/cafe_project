package HotelSystem;

// check-in record class
public class CheckIn {

    // room used for check-in
    Room room;

    // number of days staying
    int days;

    // constructor for check-in
    public CheckIn(Room r, int days) {
        // saving room
        this.room = r;

        // saving number of days
        this.days = days;
    }
}