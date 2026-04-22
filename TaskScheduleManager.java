import java.util.Scanner;

/**
 * TaskScheduleManager.java - Main program for managing tasks and schedules
 *
 * Data Structures used in the program:
 *   1. Queue (FIFO)              - TaskQueue        : General task queue
 *   2. Stack (LIFO)              - TaskStack        : History + Undo tasks
 *   3. Singly Linked List (SLL)  - DailySchedule    : Daily schedule
 *   4. Circular Linked List (CLL)- CircularSchedule : Daily recurring tasks
 *   5. Doubly Linked List (DLL)  - TaskHistory      : Bidirectional history
 *   6. Priority Queue            - PriorityTaskQueue: Tasks sorted by priority
 *
 * Algorithms used:
 *   - Iterative : Loop-based traversal in displayAll and various traverse methods
 *   - Recursive : displayScheduleRecursive (SLL), displayAllRecursive (CLL),
 *                 displayForwardRecursive / displayBackwardRecursive (DLL)
 */
public class TaskScheduleManager {
    private TaskQueue         taskQueue;      // Queue for general tasks
    private TaskStack         taskHistory;    // Stack for Undo
    private DailySchedule     schedule;       // SLL for daily schedule
    private CircularSchedule  circular;       // CLL for recurring tasks
    private TaskHistory       dllHistory;     // DLL for bidirectional history
    private PriorityTaskQueue priorityQueue;  // Priority Queue
    private Scanner           scanner;

    // Constructor initializes all objects
    public TaskScheduleManager() {
        taskQueue     = new TaskQueue();
        taskHistory   = new TaskStack();
        schedule      = new DailySchedule();
        circular      = new CircularSchedule();
        dllHistory    = new TaskHistory();
        priorityQueue = new PriorityTaskQueue();
        scanner       = new Scanner(System.in);
    }

    // Main method to run the program
    public void run() {
        System.out.println("Task and Schedule Management System");
        System.out.println("Data Structures: Queue | Stack | SLL | CLL | DLL | Priority Queue");
        System.out.println("Algorithm: Iterative | Recursive");
        System.out.println();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = getIntInput("Select menu: ");
            System.out.println();

            switch (choice) {
                // --- Queue ---
                case 1:  addTaskToQueue();               break;
                case 2:  completeNextTask();              break;
                case 3:  taskQueue.displayAll();          break;

                // --- Stack ---
                case 4:  undoLastTask();                  break;
                case 5:  taskHistory.displayHistory();    break;

                // --- SLL ---
                case 6:  addScheduleEvent();              break;
                case 7:  removeScheduleEvent();           break;
                case 8:  insertScheduleEvent();           break;
                case 9:  schedule.displaySchedule();      break;
                case 10: schedule.displayScheduleRecursive(); break;

                // --- CLL ---
                case 11: addCircularTask();               break;
                case 12: removeCircularTask();            break;
                case 13: circular.displayAll();           break;
                case 14: circular.displayAllRecursive();  break;

                // --- DLL ---
                case 15: dllHistory.displayForward();             break;
                case 16: dllHistory.displayBackward();            break;
                case 17: dllHistory.displayForwardRecursive();    break;
                case 18: dllHistory.displayBackwardRecursive();   break;

                // --- Priority Queue ---
                case 19: addPriorityTask();               break;
                case 20: completeHighestPriorityTask();   break;
                case 21: priorityQueue.displayAll();      break;

                // --- Overview ---
                case 22: showAllData();                   break;

                case 0:
                    System.out.println("Exiting the program. Thank you for using it!");
                    running = false;
                    break;
                default:
                    System.out.println("Please choose between 0-22.");
            }

            if (running) {
                System.out.println();
                System.out.print("Press Enter to continue...");
                scanner.nextLine();
                // Clear screen
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        }

        scanner.close();
    }

    // Display the main menu
    private void showMenu() {
        System.out.println();
        System.out.println("==================== MAIN MENU ====================");
        System.out.println(" [Queue - FIFO]");
        System.out.println("  1. Add task to queue");
        System.out.println("  2. Complete next task (Dequeue)");
        System.out.println("  3. View all tasks in queue");
        System.out.println("----------------------------------------------------");
        System.out.println(" [Stack - LIFO]");
        System.out.println("  4. Undo last task");
        System.out.println("  5. View task history (Stack)");
        System.out.println("----------------------------------------------------");
        System.out.println(" [Singly Linked List - Daily Schedule]");
        System.out.println("  6. Add event");
        System.out.println("  7. Remove event");
        System.out.println("  8. Insert event");
        System.out.println("  9. View schedule (Iterative)");
        System.out.println(" 10. View schedule (Recursive)");
        System.out.println("----------------------------------------------------");
        System.out.println(" [Circular Linked List - Daily Recurring Tasks]");
        System.out.println(" 11. Add recurring task");
        System.out.println(" 12. Remove recurring task");
        System.out.println(" 13. View recurring tasks (Iterative)");
        System.out.println(" 14. View recurring tasks (Recursive)");
        System.out.println("----------------------------------------------------");
        System.out.println(" [Doubly Linked List - Bidirectional History]");
        System.out.println(" 15. View history oldest to newest - Forward (Iterative)");
        System.out.println(" 16. View history newest to oldest - Backward (Iterative)");
        System.out.println(" 17. View history Forward (Recursive)");
        System.out.println(" 18. View history Backward (Recursive)");
        System.out.println("----------------------------------------------------");
        System.out.println(" [Priority Queue - Tasks sorted by priority]");
        System.out.println(" 19. Add priority task");
        System.out.println(" 20. Complete highest priority task");
        System.out.println(" 21. View all priority tasks");
        System.out.println("----------------------------------------------------");
        System.out.println(" 22. View overall data summary");
        System.out.println("  0. Exit the program");
        System.out.println("====================================================");
    }

    // --- Queue Methods ---

    // Add a task to the Queue
    private void addTaskToQueue() {
        System.out.print("Task name: ");
        String taskName = scanner.nextLine();
        Task   task     = new Task(taskName);
        taskQueue.enqueue(task);
    }

    // Complete the next task from the Queue and record it in Stack + DLL
    private void completeNextTask() {
        Task task = taskQueue.dequeue();
        if (task != null) {
            System.out.println("Task completed: " + task.getTaskName());
            taskHistory.push(task);        // Save to Stack for Undo
            dllHistory.addToHistory(task); // Save to DLL for bidirectional history
        }
    }

    // --- Stack Methods ---

    // Undo the last task back to the Queue
    private void undoLastTask() {
        Task task = taskHistory.pop();
        if (task != null) {
            System.out.println("Undone: " + task.getTaskName() + " has been put back into the queue.");
            taskQueue.enqueue(task);  // Send task back to Queue
        }
    }

    // --- SLL Methods ---

    // Add an event to the schedule
    private void addScheduleEvent() {
        System.out.print("Time (e.g. 09:00): ");
        String time     = scanner.nextLine();
        System.out.print("Activity: ");
        String activity = scanner.nextLine();
        schedule.addEvent(time, activity);
    }

    // Remove an event from the schedule
    private void removeScheduleEvent() {
        if (schedule.isEmpty()) {
            System.out.println("The schedule is empty.");
            return;
        }
        schedule.displaySchedule();
        int index = getIntInput("Position to remove: ");
        schedule.removeEvent(index);
    }

    // Insert an event into the schedule
    private void insertScheduleEvent() {
        schedule.displaySchedule();
        int index = getIntInput("Insert at position: ");
        System.out.print("Time: ");
        String time     = scanner.nextLine();
        System.out.print("Activity: ");
        String activity = scanner.nextLine();
        schedule.insertEvent(index, time, activity);
    }

    // --- CLL Methods ---

    // Add a recurring task to the Circular List
    private void addCircularTask() {
        System.out.print("Recurring task name (e.g. Exercise, Read): ");
        String task = scanner.nextLine();
        circular.addTask(task);
    }

    // Remove a recurring task from the Circular List
    private void removeCircularTask() {
        if (circular.isEmpty()) {
            System.out.println("No recurring tasks in the system.");
            return;
        }
        circular.displayAll();
        System.out.print("Task name to remove: ");
        String task = scanner.nextLine();
        circular.removeTask(task);
    }

    // --- Priority Queue Methods ---

    // Add a priority task
    private void addPriorityTask() {
        System.out.print("Task name: ");
        String taskName = scanner.nextLine();
        int priority    = getIntInput("Priority level (1-5, 5=highest): ");
        if (priority < 1 || priority > 5) {
            System.out.println("Priority level must be between 1-5.");
            return;
        }
        Task task = new Task(taskName, priority);
        priorityQueue.enqueue(task);
    }

    // Complete the highest priority task and record it in history
    private void completeHighestPriorityTask() {
        Task task = priorityQueue.dequeue();
        if (task != null) {
            System.out.println("Priority task completed: " + task.getTaskName() +
                               " [P" + task.getPriority() + "]");
            taskHistory.push(task);        // Save to Stack
            dllHistory.addToHistory(task); // Save to DLL
        }
    }

    // --- Display Overall Data ---
    private void showAllData() {
        System.out.println("\n==================== OVERALL DATA SUMMARY ====================");
        taskQueue.displayAll();
        System.out.println();
        priorityQueue.displayAll();
        System.out.println();
        schedule.displaySchedule();
        System.out.println();
        circular.displayAll();
        System.out.println();
        taskHistory.displayHistory();
        System.out.println();
        dllHistory.displayForward();
        System.out.println("\nSummary:");
        System.out.println("  Tasks in queue (Queue)    : " + taskQueue.size());
        System.out.println("  Priority tasks            : " + priorityQueue.size());
        System.out.println("  Events (SLL)              : " + schedule.size());
        System.out.println("  Recurring tasks (CLL)     : " + circular.size());
        System.out.println("  Stack history             : " + taskHistory.size());
        System.out.println("  DLL history               : " + dllHistory.size());
        System.out.println("==============================================================");
    }

    // --- Helper ---

    // Read an integer input from the user with validation
    private int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Please enter a number. " + prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    // Program entry point
    public static void main(String[] args) {
        new TaskScheduleManager().run();
    }
}
