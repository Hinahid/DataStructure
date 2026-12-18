
package busrout;

import java.util.Stack;

public class StackOperations {

    Stack<String> history = new Stack<>();

    public void addHistory(String stopName) {
        history.push(stopName);
        System.out.println("Stop added to history.");
    }

    public void goBack() {
        if (history.isEmpty()) {
            System.out.println("No previous stop available.");
        } else {
            System.out.println("Previous viewed stop: " + history.pop());
        }
    }

    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("History is empty.");
        } else {
            System.out.println("\n--- VIEW HISTORY ---");

            for (int i = history.size() - 1; i >= 0; i--) {
                System.out.println(history.get(i));
            }
        }
    }
}
