/**
 * TaskHistory.java - Manages task history using a Doubly Linked List (DLL)
 * Each node has two-directional pointers (forward and backward).
 * Allows browsing history both forward and backward.
 */
public class TaskHistory {
    private Node head;  // First node of the List
    private Node tail;  // Last node of the List
    private int  size;  // Number of nodes in the List

    // Node class of the Doubly Linked List (two-directional pointers)
    private class Node {
        Task task;  // Task data
        Node next;  // Pointer to the next node (forward)
        Node prev;  // Pointer to the previous node (backward) <-- difference from SLL

        Node(Task task) {
            this.task = task;
            this.next = null;
            this.prev = null;
        }
    }

    // Constructor creates an empty DLL
    public TaskHistory() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Add a task to the end of the DLL (Iterative)
    public void addToHistory(Task task) {
        Node newNode = new Node(task);
        if (head == null) {
            // Empty list: both head and tail point to the same node
            head = tail = newNode;
        } else {
            newNode.prev = tail;    // New node points back to old tail
            tail.next    = newNode; // Old tail points forward to new node
            tail         = newNode; // tail now points to the new node
        }
        size++;
    }

    // Display history from oldest to newest (Forward) - Iterative
    public void displayForward() {
        if (head == null) {
            System.out.println("No task history (DLL).");
            return;
        }
        System.out.println("\nFull Task History - Oldest to Newest (Doubly Linked List - Forward):");
        System.out.println("------------------------------------------");
        Node current = head;  // Start from the first node
        int  count   = 1;
        // Iterate forward to the last node
        while (current != null) {
            System.out.println(count + ". " + current.task);
            current = current.next;  // Use next to go forward
            count++;
        }
        System.out.println("------------------------------------------");
        System.out.println("Total history entries: " + size);
    }

    // Display history from newest to oldest (Backward) - Iterative
    // Takes advantage of the prev pointer, which is the key feature of DLL
    public void displayBackward() {
        if (tail == null) {
            System.out.println("No task history (DLL).");
            return;
        }
        System.out.println("\nFull Task History - Newest to Oldest (Doubly Linked List - Backward):");
        System.out.println("------------------------------------------");
        Node current = tail;  // Start from the last node
        int  count   = size;
        // Iterate backward to the first node
        while (current != null) {
            System.out.println(count + ". " + current.task);
            current = current.prev;  // Use prev to go backward (possible because of DLL)
            count--;
        }
        System.out.println("------------------------------------------");
        System.out.println("Total history entries: " + size);
    }

    // Display history from oldest to newest (Forward) - Recursive
    public void displayForwardRecursive() {
        if (head == null) {
            System.out.println("No task history (DLL).");
            return;
        }
        System.out.println("\nTask History DLL (Recursive display - Forward):");
        System.out.println("------------------------------------------");
        displayForwardHelper(head, 1);  // Start recursion from head
        System.out.println("------------------------------------------");
        System.out.println("Total history entries: " + size);
    }

    // Recursive helper function for DLL Forward
    private void displayForwardHelper(Node current, int count) {
        if (current == null) return;  // Base Case: reached end of list, stop
        System.out.println(count + ". " + current.task);
        displayForwardHelper(current.next, count + 1);  // Recursive Call: go forward
    }

    // Display history from newest to oldest (Backward) - Recursive
    public void displayBackwardRecursive() {
        if (tail == null) {
            System.out.println("No task history (DLL).");
            return;
        }
        System.out.println("\nTask History DLL (Recursive display - Backward):");
        System.out.println("------------------------------------------");
        displayBackwardHelper(tail, size);  // Start recursion from tail
        System.out.println("------------------------------------------");
        System.out.println("Total history entries: " + size);
    }

    // Recursive helper function for DLL Backward
    private void displayBackwardHelper(Node current, int count) {
        if (current == null) return;  // Base Case: reached start of list, stop
        System.out.println(count + ". " + current.task);
        displayBackwardHelper(current.prev, count - 1);  // Recursive Call: go backward
    }

    // Return the number of history entries
    public int size() { return size; }

    // Check whether the List is empty
    public boolean isEmpty() { return head == null; }
}
