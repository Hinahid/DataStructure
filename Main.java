
package busrout;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayOperation array = new ArrayOperation();
        SinglyLinkedList singly = new SinglyLinkedList();
        DoublyLinkedList doubly = new DoublyLinkedList();
        CircularLinkedList circular = new CircularLinkedList();
        QueueOperations queue = new QueueOperations();
        StackOperations stack = new StackOperations();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" BUS STOP AND ROUTE DIRECTORY");
            System.out.println("================================");
            System.out.println("1. Add Bus Stop");
            System.out.println("2. Display Bus Stops");
            System.out.println("3. Search Bus Stop");
            System.out.println("4. Singly Linked List");
            System.out.println("5. Doubly Linked List");
            System.out.println("6. Circular Linked List");
            System.out.println("7. Add Passenger to Queue");
            System.out.println("8. Serve Passenger");
            System.out.println("9. Display Passenger Queue");
            System.out.println("10. Add Viewed Stop to Stack");
            System.out.println("11. Go Back Using Stack");
            System.out.println("12. Display Stack History");
            System.out.println("13. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Stop Code: ");
                    int code = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Stop Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Location: ");
                    String location = sc.nextLine();

                    BusStop stop =
                        new BusStop(code, name, location);

                    array.addStop(stop);
                    singly.add(stop);
                    doubly.add(stop);
                    circular.add(stop);
                    break;

                case 2:
                    array.displayStops();
                    break;

                case 3:
                    System.out.print("Enter Stop Name to Search: ");
                    String searchName = sc.nextLine();

                    BusStop result = LinearSearch.search(
                        array.getStops(),
                        array.getCount(),
                        searchName
                    );

                    if (result != null) {
                        System.out.println("Bus Stop Found!");
                        result.display();
                        stack.addHistory(result.stopName);
                    } else {
                        System.out.println("Bus Stop Not Found!");
                    }
                    break;

                case 4:
                    singly.display();
                    break;

                case 5:
                    doubly.displayForward();
                    doubly.displayBackward();
                    break;

                case 6:
                    circular.display();
                    break;

                case 7:
                    System.out.print("Enter Passenger Name: ");
                    String passenger = sc.nextLine();
                    queue.addPassenger(passenger);
                    break;

                case 8:
                    queue.servePassenger();
                    break;

                case 9:
                    queue.displayQueue();
                    break;

                case 10:
                    System.out.print("Enter Viewed Stop Name: ");
                    String viewed = sc.nextLine();
                    stack.addHistory(viewed);
                    break;

                case 11:
                    stack.goBack();
                    break;

                case 12:
                    stack.displayHistory();
                    break;

                case 13:
                    System.out.println("Thank you for using the Bus Stop Directory!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 13);

        sc.close();
    }
}
