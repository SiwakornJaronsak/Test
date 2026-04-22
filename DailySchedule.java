/**
 * DailySchedule.java - Manages daily schedule using a Singly Linked List (SLL)
 * Each node points in one direction (forward) and cannot go back.
 * Supports adding, removing, and inserting events + Recursive display
 */
public class DailySchedule {
    private Node head;  // First node of the Linked List
    private int  size;  // Number of events

    // Node class of the Singly Linked List (single-direction pointer)
    private class Node {
        ScheduleEvent event;  // Event data
        Node          next;   // Pointer to the next node (one direction)

        Node(ScheduleEvent event) {
            this.event = event;
            this.next  = null;
        }
    }

    // Constructor creates an empty Linked List
    public DailySchedule() {
        this.head = null;
        this.size = 0;
    }

    // Add an event to the end of the List (Iterative)
    public void addEvent(String time, String activity) {
        ScheduleEvent event   = new ScheduleEvent(time, activity);
        Node          newNode = new Node(event);

        if (head == null) {
            head = newNode;  // If list is empty, head points to new node
        } else {
            // Traverse to the last node (Iterative)
            Node current = head;
            while (current.next != null) current = current.next;
            current.next = newNode;  // Attach new node at the end
        }
        size++;
        System.out.println("Event added: " + time + " - " + activity);
    }

    // Remove an event by position (1-indexed) - Iterative
    public void removeEvent(int index) {
        if (head == null || index < 1 || index > size) {
            System.out.println("Event not found at position " + index);
            return;
        }

        if (index == 1) {
            // Remove the first node
            System.out.println("Event removed: " + head.event);
            head = head.next;
            size--;
            return;
        }

        // Traverse to the node before the target position
        Node current = head;
        for (int i = 1; i < index - 1; i++) current = current.next;
        System.out.println("Event removed: " + current.next.event);
        current.next = current.next.next;  // Skip the target node
        size--;
    }

    // Insert an event at any position (1-indexed) - Iterative
    public void insertEvent(int index, String time, String activity) {
        if (index < 1 || index > size + 1) {
            System.out.println("Invalid position.");
            return;
        }

        ScheduleEvent event   = new ScheduleEvent(time, activity);
        Node          newNode = new Node(event);

        if (index == 1) {
            // Insert at the first position
            newNode.next = head;
            head         = newNode;
        } else {
            // Traverse to the node before the target position
            Node current = head;
            for (int i = 1; i < index - 1; i++) current = current.next;
            newNode.next = current.next;  // New node points to the next node
            current.next = newNode;       // Previous node points to new node
        }
        size++;
        System.out.println("Event inserted: " + time + " - " + activity);
    }

    // Display the schedule (Iterative)
    public void displaySchedule() {
        if (head == null) {
            System.out.println("The schedule is empty.");
            return;
        }
        System.out.println("\nDaily Schedule (Singly Linked List):");
        System.out.println("------------------------------------------");
        Node current = head;
        int  count   = 1;
        while (current != null) {
            System.out.println(count + ". " + current.event);
            current = current.next;
            count++;
        }
        System.out.println("------------------------------------------");
        System.out.println("Total events: " + size);
    }

    // Display the schedule (Recursive)
    public void displayScheduleRecursive() {
        if (head == null) {
            System.out.println("The schedule is empty.");
            return;
        }
        System.out.println("\nDaily Schedule (SLL - Recursive display):");
        System.out.println("------------------------------------------");
        displayRecursiveHelper(head, 1);  // Start recursion from head
        System.out.println("------------------------------------------");
        System.out.println("Total events: " + size);
    }

    // Recursive helper function (receives current node and sequence number)
    private void displayRecursiveHelper(Node current, int count) {
        if (current == null) return;  // Base Case: reached last node, stop
        System.out.println(count + ". " + current.event);
        displayRecursiveHelper(current.next, count + 1);  // Recursive Call: move to next node
    }

    // Check whether the List is empty
    public boolean isEmpty() { return head == null; }

    // Return the number of events
    public int size() { return size; }
}
