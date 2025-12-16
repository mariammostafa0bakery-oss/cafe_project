package HotelSystem;

// base class for all people in the system
public abstract class Person {

    // person's name
    protected String name;

    // person's ID number
    protected int id;

    // constructor to set name and ID
    public Person(String name, int id) {
        // saving name
        this.name = name;

        // saving ID
        this.id = id;
    }

    // method to show person information
    public abstract void displayInfo();
}