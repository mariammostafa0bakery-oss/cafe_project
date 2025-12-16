package HotelSystem;

import java.util.*;

public class HotelSystem {

    // list of all rooms
    ArrayList<Room> rooms = new ArrayList<>();

    // list of booking operations
    ArrayList<Booking> bookings = new ArrayList<>();

    // list of check-in operations
    ArrayList<CheckIn> checkIns = new ArrayList<>();

    // constructor (adding initial rooms)
    public HotelSystem() {
        // adding rooms
        rooms.add(new Room("103", 200));
        rooms.add(new Room("101", 100));
        rooms.add(new Room("102", 150));
    }

    // finding room by room number
    public Room findRoom(String number) {
        // looping through rooms
        for (Room r : rooms) {
            // checking match
            if (r.roomNumber.equals(number)) {
                return r;
            }
        }
        return null;
    }

    // showing available rooms (not booked)
    public void searchRoom() {
        boolean found = false;

        // checking each room
        for (Room r : rooms) {
            if (!r.isBooked) { // room is available
                System.out.println("Available: " + r.roomNumber + " | Price: " + r.price);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    // searching rooms under a max price
    public void searchRoom(double maxPrice) {
        boolean found = false;

        // looping through rooms
        for (Room r : rooms) {
            // checking availability + price limit
            if (!r.isBooked && r.price <= maxPrice) {
                System.out.println("Available => " + maxPrice + ": " + r.roomNumber);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms under this price.");
        }
    }

    // booking a room
    public void bookRoom(Customer c, String number, int days) {

        // checking if room exists
        Room r = findRoom(number);

        if (r == null) {
            System.out.println("Room not found.");
            return;
        }

        // room already taken
        if (r.isBooked) {
            System.out.println("Room already booked or checked-in.");
            return;
        }

        // marking room as booked
        r.isBooked = true;

        // creating booking record
        bookings.add(new Booking(c, r, days));

        System.out.println("Online Booking Completed for Room " + number);
    }

    // cancel booking
    public void cancelBooking(String number) {
        for (Booking b : bookings) {
            // checking room number
            if (b.room.roomNumber.equals(number)) {

                // freeing room
                b.room.isBooked = false;

                // removing booking record
                bookings.remove(b);

                System.out.println("Booking canceled.");
                return;
            }
        }

        System.out.println("No booking found.");
    }

    // doing check-in
    public void checkIn(String number, int days) {

        // checking if room exists
        Room r = findRoom(number);

        if (r == null) {
            System.out.println("Room not found.");
            return;
        }

        // checking if room is available
        if (r.isBooked) {
            System.out.println("This room is already reserved.");
            return;
        }

        // marking room as used
        r.isBooked = true;

        // adding check-in record
        checkIns.add(new CheckIn(r, days));

        System.out.println("Checked-In Room " + number + " for " + days + " nights.");
    }

    // doing check-out for both booking and check-in
    public void checkOut(String number) {

        // first checking check-in operations
        for (CheckIn ci : checkIns) {
            if (ci.room.roomNumber.equals(number)) {

                // calculating bill
                double bill = ci.days * ci.room.price;

                System.out.println("Checked-Out (Check-In) Room " + number + ". Bill: " + bill + "$");

                // freeing room
                ci.room.isBooked = false;

                checkIns.remove(ci);
                return;
            }
        }

        // then checking booking operations
        for (Booking b : bookings) {
            if (b.room.roomNumber.equals(number)) {

                // calculating bill
                double bill = b.calculateBill();

                System.out.println("Checked-Out (Booking) Room " + number + ". Bill: " + bill + "$");

                // freeing room
                b.room.isBooked = false;

                bookings.remove(b);
                return;
            }
        }

        System.out.println("Room not found in Check-In or Booking.");
    }

    // sorting available rooms by price
    public void sortAvailableRooms() {

        // collecting available rooms
        ArrayList<Room> availableRooms = new ArrayList<>();

        for (Room r : rooms) {
            // checking room availability
            if (!r.isBooked) {
                availableRooms.add(r);
            }
        }

        // no available rooms
        if (availableRooms.isEmpty()) {
            System.out.println("No available rooms to sort.");
            return;
        }

        // sorting
        for (int i = 0; i < availableRooms.size() - 1; i++) {

            for (int j = 0; j < availableRooms.size() - i - 1; j++) {

                // comparing prices
                if (availableRooms.get(j).price > availableRooms.get(j + 1).price) {

                    // swapping rooms
                    Room temp = availableRooms.get(j);
                    availableRooms.set(j, availableRooms.get(j + 1));
                    availableRooms.set(j + 1, temp);
                }
            }
        }

        // printing sorted rooms
        System.out.println("Available Rooms Sorted by Price:");

        for (Room r : availableRooms) {
            System.out.println("Room " + r.roomNumber + " | Price: " + r.price);
        }
    }
}
