
package busrout;

public class DoublyLinkedList {

    class Node {
        BusStop data;
        Node prev;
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
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void displayForward() {
        Node temp = head;

        System.out.println("\n--- FORWARD DIRECTION ---");

        while (temp != null) {
            System.out.print(temp.data.stopName + " <-> ");
            temp = temp.next;
        }

        System.out.println("END");
    }

    public void displayBackward() {
        Node temp = tail;

        System.out.println("\n--- BACKWARD DIRECTION ---");

        while (temp != null) {
            System.out.print(temp.data.stopName + " <-> ");
            temp = temp.prev;
        }

        System.out.println("START");
    }
}
