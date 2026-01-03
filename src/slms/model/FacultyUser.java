package slms.model;

public class FacultyUser extends User {

        public FacultyUser(String userId, String name, String email, String contactNo) {
        super(userId, name, email, contactNo, "Faculty");
        setFineStrategy(new FacultyFine());
    }

}
