package slms.model;

public class FacultyFine implements FineStrategy {

    public int calculateFine(int daysLate) {
        return daysLate * 20; // 20 per day
    }
}
