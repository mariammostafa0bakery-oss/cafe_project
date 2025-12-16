package HotelSystem;

// staff class extending person
public class Staff extends Person {

    // staff constructor
    public Staff(String name, int id) {
        // calling parent constructor
        super(name, id);
    }

    // displaying staff information
    @Override
    public void displayInfo() {
        // printing staff data
        System.out.println("Staff: " + name + " | ID: " + id);
    }
}
