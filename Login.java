package HotelSystem;

// login class
public class Login {

    // stored admin username
    private String adminUser = "admin";

    // stored admin password
    private String adminPass = "123";

    // checking login credentials
    public boolean login(String user, String pass) {
        // return true only if both match
        return user.equals(adminUser) && pass.equals(adminPass);
    }
}