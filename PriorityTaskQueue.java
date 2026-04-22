/**
 * PriorityTaskQueue.java - Manages tasks by priority using a Sorted Linked List
 * Tasks with higher priority are always placed at the front.
 */
public class PriorityTaskQueue {
    private Node head;  // Front node (highest priority)
    private int  size;  // Number of tasks in the Queue

    // Node class of the Priority Queue
    private class Node {
        Task task;  // Task data
        Node next;  // Pointer to the next node

        Node(Task task) {
            this.task = task;
            this.next = null;
        }
    }

    // Constructor creates an empty Priority Queue
    public PriorityTaskQueue() {
        this.head = null;
        this.size = 0;
    }

    // Add a task sorted by priority, highest at front (Iterative)
    public void enqueue(Task task) {
        Node newNode = new Node(task);

        if (head == null || task.getPriority() > head.task.getPriority()) {
            // Insert at front if Queue is empty or priority is higher than all nodes
            newNode.next = head;
            head         = newNode;
        } else {
            // Find the correct position (Iterative)
            Node current = head;
            while (current.next != null &&
                   current.next.task.getPriority() >= task.getPriority()) {
                current = current.next;
            }
            newNode.next  = current.next;  // Insert new node at the correct position
            current.next  = newNode;
        }

        size++;
        System.out.println("Priority task added [P" + task.getPriority() + "]: " + task.getTaskName());
    }

    // Remove the task with the highest priority (Dequeue)
    public Task dequeue() {
        if (isEmpty()) {
            System.out.println("No priority tasks in the system.");
            return null;
        }
        Task task = head.task;  // Highest priority task is at head
        head      = head.next;
        size--;
        return task;
    }

    // View the highest priority task without removing it (Peek)
    public Task peek() {
        return isEmpty() ? null : head.task;
    }

    // Check whether the Queue is empty
    public boolean isEmpty() { return head == null; }

    // Return the number of tasks
    public int size() { return size; }

    // Display all tasks sorted by priority (Iterative)
    public void displayAll() {
        if (isEmpty()) {
            System.out.println("No priority tasks in the system.");
            return;
        }
        System.out.println("\nPriority Task Queue (highest priority at top):");
        System.out.println("------------------------------------------");
        Node current = head;
        int  count   = 1;
        // Iterate from highest to lowest priority
        while (current != null) {
            System.out.println(count + ". " + current.task);
            current = current.next;
            count++;
        }
        System.out.println("------------------------------------------");
        System.out.println("Total priority tasks: " + size);
    }
}
