package slms.model;

public class User {

    private String userId;
    private String name;
    private String email;
    private String contactNo;
    private String membershipType;

    public User(String userId, String name, String email, String contactNo, String membershipType) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.contactNo = contactNo;
        this.membershipType = membershipType;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    // will be used later for Observer pattern
    public void update(String message) {
        System.out.println("Notification for " + name + ": " + message);
    }
    
    private FineStrategy fineStrategy;

    public FineStrategy getFineStrategy() {
        return fineStrategy;
    }

    public void setFineStrategy(FineStrategy fineStrategy) {
        this.fineStrategy = fineStrategy;
    }

    private int totalBorrowedCount;

    public int getTotalBorrowedCount() {
        return totalBorrowedCount;
    }

    public void increaseTotalBorrowedCount() {
        totalBorrowedCount = totalBorrowedCount + 1;
    }
    
    private boolean hasOverdue;

    public boolean isHasOverdue() {
        return hasOverdue;
    }

    public void setHasOverdue(boolean hasOverdue) {
        this.hasOverdue = hasOverdue;
    }


    
    

}
