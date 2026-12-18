
package busrout;

public class SinglyLinkedList {

    class Node {
        BusStop data;
        Node next;

        Node(BusStop data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    public void add(BusStop stop) {
        Node newNode = new Node(stop);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public void display() {
        Node temp = head;

        if (temp == null) {
            System.out.println("No stops available.");
            return;
        }

        System.out.println("\n--- FORWARD ROUTE ---");

        while (temp != null) {
            System.out.print(temp.data.stopName + " -> ");
            temp = temp.next;
        }

        System.out.println("END");
    }
}
