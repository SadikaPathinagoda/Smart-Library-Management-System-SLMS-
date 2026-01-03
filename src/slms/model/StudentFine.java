package slms.model;

public class StudentFine implements FineStrategy {

    public int calculateFine(int daysLate) {
        return daysLate * 50; // 50 per day
    }
}
