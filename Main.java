package HotelSystem;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        // creating scanner for input
        Scanner input = new Scanner(System.in);

        // creating login object
        Login login = new Login();

        // reading username
        System.out.print("Enter Staff Username: ");
        String user = input.nextLine();

        // reading password
        System.out.print("Enter Staff Password: ");
        String pass = input.nextLine();

        // checking login
        if (!login.login(user, pass)) {
            System.out.println("Login failed!");
            return;
        }

        System.out.println("Login Successful!");

        // creating hotel system object
        HotelSystem hotel = new HotelSystem();

        // reading customer name
        System.out.print("Enter Customer name: ");
        String name = input.nextLine();

        // reading customer ID
        System.out.print("Enter Customer ID: ");
        int id = input.nextInt();
        input.nextLine();

        // creating customer object
        Customer customer = new Customer(name, id);

        // program loop
        while (true) {

            // showing menu
            System.out.println("\n====== HOTEL MENU ======");
            System.out.println("1. Show available rooms");
            System.out.println("2. Search rooms by max price");
            System.out.println("3. Online Booking");
            System.out.println("4. Cancel booking");
            System.out.println("5. Check-In");
            System.out.println("6. Check-Out");
            System.out.println("7. Sort available rooms by price");
            System.out.println("8. Exit");
            System.out.print("Choose: ");

            // reading menu choice
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    // showing available rooms
                    hotel.searchRoom();
                    break;

                case 2:
                    // searching rooms under a max price
                    System.out.print("Enter max price: ");
                    double maxPrice = input.nextDouble();
                    hotel.searchRoom(maxPrice);
                    break;

                case 3:
                    // booking a room
                    System.out.print("Enter room number: ");
                    String bNum = input.nextLine();
                    System.out.print("Enter number of nights: ");
                    int bDays = input.nextInt();
                    hotel.bookRoom(customer, bNum, bDays);
                    break;

                case 4:
                    // canceling booking
                    System.out.print("Enter room number: ");
                    String cNum = input.nextLine();
                    hotel.cancelBooking(cNum);
                    break;

                case 5:
                    // performing check-in
                    System.out.print("Enter room number: ");
                    String inNum = input.nextLine();

                    // checking if room exists
                    Room rr = hotel.findRoom(inNum);
                    if (rr == null) {
                        System.out.println("Room not found!");
                        break;
                    }

                    System.out.print("Enter nights: ");
                    int nights = input.nextInt();

                    hotel.checkIn(inNum, nights);
                    break;

                case 6:
                    // performing check-out
                    System.out.print("Enter room number: ");
                    String outNum = input.nextLine();
                    hotel.checkOut(outNum);
                    break;

                case 7:
                    // sorting available rooms by price manually
                    hotel.sortAvailableRooms();
                    break;
                    
                case 8:
                    // exiting program
                    System.out.println("Exiting...");
                    return;

                default:
                    // invalid choice
                    System.out.println("Invalid choice.");
            }
        }
    }
}