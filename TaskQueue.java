/**
 * TaskQueue.java - Manages tasks using a Queue (FIFO - First In First Out)
 * Tasks added first will be processed first, like a waiting line
 */
public class TaskQueue {
    private Node front;  // Front node of the Queue
    private Node rear;   // Rear node of the Queue
    private int  size;   // Number of tasks in the Queue

    // Node class for storing each task in the Queue
    private class Node {
        Task task;  // Task data
        Node next;  // Pointer to the next node

        Node(Task task) {
            this.task = task;
            this.next = null;
        }
    }

    // Constructor creates an empty Queue
    public TaskQueue() {
        this.front = null;
        this.rear  = null;
        this.size  = 0;
    }

    // Add a task to the rear of the Queue (Enqueue)
    public void enqueue(Task task) {
        Node newNode = new Node(task);
        if (isEmpty()) {
            front = rear = newNode;  // If Queue is empty, both front and rear point to same node
        } else {
            rear.next = newNode;     // Attach new node at the rear
            rear      = newNode;     // Move rear to the new node
        }
        size++;
        System.out.println("Task added to queue: " + task.getTaskName());
    }

    // Remove a task from the front of the Queue (Dequeue)
    public Task dequeue() {
        if (isEmpty()) {
            System.out.println("The task queue is empty.");
            return null;
        }
        Task task = front.task;     // Store the task to remove
        front     = front.next;     // Move front to the next node
        if (front == null) rear = null;  // If Queue is empty, set rear to null as well
        size--;
        return task;
    }

    // View the front task without removing it (Peek)
    public Task peek() {
        return isEmpty() ? null : front.task;
    }

    // Check whether the Queue is empty
    public boolean isEmpty() { return front == null; }

    // Return the number of tasks in the Queue
    public int size() { return size; }

    // Display all tasks in the Queue (Iterative)
    public void displayAll() {
        if (isEmpty()) {
            System.out.println("The task queue is empty.");
            return;
        }
        System.out.println("\nTask Queue (FIFO - first task in will be processed first):");
        System.out.println("------------------------------------------");
        Node current = front;  // Start from the front node
        int  count   = 1;
        // Iterate from front to rear
        while (current != null) {
            System.out.println(count + ". " + current.task);
            current = current.next;
            count++;
        }
        System.out.println("------------------------------------------");
        System.out.println("Tasks in queue: " + size);
    }
}
