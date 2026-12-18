
package busrout;

public class CircularLinkedList {

    class Node {
        BusStop data;
        Node next;

        Node(BusStop data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    public void add(BusStop stop) {
        Node newNode = new Node(stop);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    public void display() {
        if (head == null) {
            System.out.println("No circular route available.");
            return;
        }

        Node temp = head;

        System.out.println("\n--- CIRCULAR BUS ROUTE ---");

        do {
            System.out.print(temp.data.stopName + " -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("BACK TO START");
    }
}
