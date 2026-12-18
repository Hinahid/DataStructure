
package busrout;

import java.util.LinkedList;
import java.util.Queue;

public class QueueOperations {

    Queue<String> passengerQueue = new LinkedList<>();

    public void addPassenger(String name) {
        passengerQueue.add(name);
        System.out.println("Passenger added to queue.");
    }

    public void servePassenger() {
        if (passengerQueue.isEmpty()) {
            System.out.println("Queue is empty.");
        } else {
            String name = passengerQueue.poll();
            System.out.println("Serving passenger: " + name);
        }
    }

    public void displayQueue() {
        if (passengerQueue.isEmpty()) {
            System.out.println("No passengers waiting.");
        } else {
            System.out.println("\n--- PASSENGER QUEUE ---");
            for (String name : passengerQueue) {
                System.out.println(name);
            }
        }
    }
}
