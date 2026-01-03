package slms.model;

public class GuestFine implements FineStrategy {

    public int calculateFine(int daysLate) {
        return daysLate * 100; // 100 per day
    }
}
