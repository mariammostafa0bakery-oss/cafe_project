package HotelSystem;

// customer class extending person
public class Customer extends Person {

    // customer constructor
    public Customer(String name, int id) {
        // calling parent constructor
        super(name, id);
    }

    // displaying customer information
    @Override
    public void displayInfo() {
        // printing customer data
        System.out.println("Customer: " + name + " | ID: " + id);
    }
}