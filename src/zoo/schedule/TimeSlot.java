package zoo.schedule;

public enum TimeSlot {
    MORNING("08:00-10:00"),
    LATE_MORNING("10:00-12:00"),
    AFTERNOON("12:00-14:00"),
    LATE_AFTERNOON("14:00-16:00"),
    EVENING("16:00-18:00"),
    LATE_EVENING("18:00-20:00");
    
    private final String timeRange;
    
    TimeSlot(String timeRange) {
        this.timeRange = timeRange;
    }
    
    @Override
    public String toString() {
        return timeRange;
    }
}
