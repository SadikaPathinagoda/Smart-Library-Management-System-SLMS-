package slms.model;

public class StudentUser extends User {

        public StudentUser(String userId, String name, String email, String contactNo) {
        super(userId, name, email, contactNo, "Student");
        setFineStrategy(new StudentFine());
    }

}
