package Prabhanshu;  // Fine, your package
// Remove this import—it's for DOM Nodes, not yours! Causes conflicts.
import org.w3c.dom.Node;  // <-- DELETE THIS LINE
public class LL {
    private Node head;  // Uppercase 'N' for class name consistency
    private Node tail;
    private int size;
    public LL() {
        this.size = 0;
        this.head = null;  // Explicitly null for safety
        this.tail = null;
    }
    public void insertAtFirst(int value) {  // CamelCase for method names (convention)
        Node newNode = new Node(value);  // Uppercase 'N'; renamed for clarity (optional)
        newNode.next = head;
        head = newNode;
        if (size == 0) {
            tail = head;
        }
        size++;
    }
    public void insertAtLast(int value) {
        Node newNode = new Node(value);  // Same here
        if (size == 0) {  // Handle empty list FIRST—avoids null tail.next
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }
    public void display() {
        Node temp = head;
        if (head == null) {  // Optional: Handle empty list
            System.out.println("List is empty");
            return;
        }
        while (temp != null) {
            System.out.print(temp.value + " -> ");  // Added arrow for visual
            temp = temp.next;
        }
        System.out.println("null");  // Mark end
    }
    // Inner class: Uppercase 'N' (Java convention: classes start with uppercase)
    private class Node {  // <-- 'Node', not 'node'
        private int value;
        private Node next;  // Uppercase 'N' here too
        public Node(int value) {
            this.value = value;
            this.next = null;  // Default next to null
        }
        public Node(int value, Node next) {  // Overloaded constructor (good!)
            this.value = value;
            this.next = next;
        }
    }
}