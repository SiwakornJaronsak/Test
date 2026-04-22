/**
 * ScheduleEvent.java - Class for storing schedule event data
 */
public class ScheduleEvent {
    private String time;      // Event time, e.g. "09:00"
    private String activity;  // Event name

    // Constructor that accepts time and event name
    public ScheduleEvent(String time, String activity) {
        this.time     = time;
        this.activity = activity;
    }

    // Getter methods
    public String getTime()     { return time; }
    public String getActivity() { return activity; }

    // Display event data as a String
    @Override
    public String toString() {
        return time + " - " + activity;
    }
}
