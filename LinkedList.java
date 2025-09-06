public class LinkedList {
    Node head; // The first node in the list. Also called the head.

    // Constructor
    public LinkedList() {
        this.head = null; // An empty list has a null head
    }

    // Method to add a node at the beginning of the list
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = this.head;
        this.head = newNode;
    }

    // Method to remove the first node and return its data
    public int removeFirst() {
        if (head == null) {
            throw new RuntimeException("Cannot remove from an empty list.");
        }
        int data = this.head.data;
        this.head = this.head.next;
        return data;
    }

    // Method to display all the nodes in the list
    public void displayList() {
        System.out.print("List (head -> tail): ");
        Node current = this.head; // Start traversal from the head

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next; // Move to the next node
        }
        System.out.println("null");
    }

    // Main method to test the LinkedList implementation
    public static void main(String[] args) {
        LinkedList myList = new LinkedList();

        System.out.println("Adding 30 to the front...");
        myList.addFirst(30);
        myList.displayList();

        System.out.println("Adding 20 to the front...");
        myList.addFirst(20);
        myList.displayList();

        System.out.println("Adding 10 to the front...");
        myList.addFirst(10);
        myList.displayList();
    }
}