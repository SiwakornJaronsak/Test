/**
 * Task.java - Class for storing task data
 * Used as the main model for all data structures in the program
 */
public class Task {
    private String taskName;   // Task name
    private int    priority;   // Priority level 1-5 (5 = highest priority)
    private String timestamp;  // Time when the task was added

    // Constructor for a general task (no priority level)
    public Task(String taskName) {
        this.taskName  = taskName;
        this.priority  = 0;
        this.timestamp = getCurrentTime();
    }

    // Constructor for a task with a priority level
    public Task(String taskName, int priority) {
        this.taskName  = taskName;
        this.priority  = priority;
        this.timestamp = getCurrentTime();
    }

    // Get the current time in HH:mm:ss format
    private String getCurrentTime() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("HH:mm:ss");
        return sdf.format(new java.util.Date());
    }

    // Getter methods
    public String getTaskName()  { return taskName; }
    public int    getPriority()  { return priority; }
    public String getTimestamp() { return timestamp; }

    // Display task information as a String
    @Override
    public String toString() {
        if (priority > 0) {
            return "[P" + priority + "] " + taskName + " (Added at: " + timestamp + ")";
        }
        return taskName + " (Added at: " + timestamp + ")";
    }
}
