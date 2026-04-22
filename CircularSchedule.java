/**
 * CircularSchedule.java - Manages recurring tasks using a Circular Linked List (CLL)
 * The last node always points back to the first node, allowing infinite traversal.
 * Ideal for tasks that repeat daily, such as daily routine tasks.
 */
public class CircularSchedule {
    private Node tail;  // Store tail because tail.next = head (circular)
    private int  size;  // Number of nodes in the List

    // Node class of the Circular Linked List
    private class Node {
        String task;  // Recurring task name
        Node   next;  // Pointer to next node (last node points back to head)

        Node(String task) {
            this.task = task;
            this.next = null;
        }
    }

    // Constructor creates an empty CLL
    public CircularSchedule() {
        this.tail = null;
        this.size = 0;
    }

    // Add a recurring task to the end of the CLL (Iterative)
    public void addTask(String task) {
        Node newNode = new Node(task);
        if (tail == null) {
            // First node: points to itself to create the circle
            newNode.next = newNode;
            tail         = newNode;
        } else {
            // Insert new node between tail and head, then move tail
            newNode.next = tail.next;  // New node points to head
            tail.next    = newNode;    // Old tail points to new node
            tail         = newNode;    // New node becomes the new tail
        }
        size++;
        System.out.println("Recurring task added: " + task);
    }

    // Remove a recurring task by name (Iterative)
    public void removeTask(String task) {
        if (tail == null) {
            System.out.println("No recurring tasks in the system.");
            return;
        }

        Node head    = tail.next;  // Find head from tail.next
        Node current = head;
        Node prev    = tail;

        // Traverse to find the target node (at most 'size' iterations)
        for (int i = 0; i < size; i++) {
            if (current.task.equals(task)) {
                if (size == 1) {
                    // Only one node, clear the List
                    tail = null;
                } else {
                    prev.next = current.next;  // Skip the target node
                    if (current == tail) tail  = prev;  // If removing tail, move tail back
                }
                size--;
                System.out.println("Recurring task removed: " + task);
                return;
            }
            prev    = current;
            current = current.next;
        }
        System.out.println("Task not found: " + task);
    }

    // Display all recurring tasks for one cycle (Iterative)
    public void displayAll() {
        if (tail == null) {
            System.out.println("No recurring tasks.");
            return;
        }
        System.out.println("\nDaily Recurring Tasks (Circular Linked List):");
        System.out.println("------------------------------------------");
        Node head    = tail.next;  // Start from head
        Node current = head;
        int  count   = 1;
        // Traverse one full cycle by counting nodes
        do {
            System.out.println(count + ". " + current.task + " --> ");
            current = current.next;
            count++;
        } while (current != head);
        System.out.println("(Loops back to: " + head.task + ")");
        System.out.println("------------------------------------------");
        System.out.println("Total recurring tasks: " + size);
    }

    // Display all recurring tasks for one cycle (Recursive)
    public void displayAllRecursive() {
        if (tail == null) {
            System.out.println("No recurring tasks.");
            return;
        }
        System.out.println("\nDaily Recurring Tasks (CLL - Recursive display):");
        System.out.println("------------------------------------------");
        Node head = tail.next;
        displayRecursiveHelper(head, head, 1, false);  // Pass head to detect full cycle
        System.out.println("(Loops back to: " + head.task + ")");
        System.out.println("------------------------------------------");
        System.out.println("Total recurring tasks: " + size);
    }

    // Recursive helper function for CLL
    // current = current node, head = first node, count = order, started = whether traversal has started
    private void displayRecursiveHelper(Node current, Node head, int count, boolean started) {
        if (started && current == head) return;  // Base Case: full cycle complete, stop
        System.out.println(count + ". " + current.task + " --> ");
        displayRecursiveHelper(current.next, head, count + 1, true);  // Recursive Call
    }

    // Check whether the List is empty
    public boolean isEmpty() { return tail == null; }

    // Return the number of tasks
    public int size() { return size; }
}
