package slms.model;

public class GuestUser extends User {

    public GuestUser(String userId, String name, String email, String contactNo) {
        super(userId, name, email, contactNo, "Guest");
        setFineStrategy(new GuestFine());
    }

}
