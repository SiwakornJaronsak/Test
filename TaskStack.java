/**
 * TaskStack.java - Stores completed task history using a Stack (LIFO - Last In First Out)
 * The most recently completed task will be undone first, like Ctrl+Z in any application
 */
public class TaskStack {
    private Node top;   // Top node of the Stack
    private int  size;  // Number of tasks in the Stack

    // Node class for storing each task in the Stack
    private class Node {
        Task task;  // Task data
        Node next;  // Pointer to the next node (below)

        Node(Task task) {
            this.task = task;
            this.next = null;
        }
    }

    // Constructor creates an empty Stack
    public TaskStack() {
        this.top  = null;
        this.size = 0;
    }

    // Add a task to the top of the Stack (Push)
    public void push(Task task) {
        Node newNode = new Node(task);
        newNode.next = top;      // New node points to the current top
        top          = newNode;  // top now points to the new node
        size++;
    }

    // Remove a task from the top of the Stack (Pop)
    public Task pop() {
        if (isEmpty()) {
            System.out.println("No task history available.");
            return null;
        }
        Task task = top.task;   // Store the top task
        top       = top.next;   // Move top to the next node
        size--;
        return task;
    }

    // View the top task without removing it (Peek)
    public Task peek() {
        return isEmpty() ? null : top.task;
    }

    // Check whether the Stack is empty
    public boolean isEmpty() { return top == null; }

    // Return the number of tasks in the Stack
    public int size() { return size; }

    // Display all task history (Iterative)
    public void displayHistory() {
        if (isEmpty()) {
            System.out.println("No completed tasks yet.");
            return;
        }
        System.out.println("\nTask History (LIFO - most recent task is on top):");
        System.out.println("------------------------------------------");
        Node current = top;  // Start from the top node
        int  count   = 1;
        // Iterate from top to bottom
        while (current != null) {
            System.out.println(count + ". " + current.task);
            current = current.next;
            count++;
        }
        System.out.println("------------------------------------------");
        System.out.println("Completed tasks: " + size);
    }
}
