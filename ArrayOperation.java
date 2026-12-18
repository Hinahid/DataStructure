
package busrout;

public class ArrayOperation {
    BusStop[] stops = new BusStop[100];
    int count = 0;

    public void addStop(BusStop stop) {
        if (count < stops.length) {
            stops[count] = stop;
            count++;
            System.out.println("Bus stop added successfully!");
        } else {
            System.out.println("Array is full!");
        }
    }

    public void displayStops() {
        if (count == 0) {
            System.out.println("No bus stops available.");
            return;
        }

        System.out.println("\n--- BUS STOP DETAILS ---");

        for (int i = 0; i < count; i++) {
            System.out.println(stops[i]);
        }
    }

    public int getCount() {
        return count;
    }

    public BusStop[] getStops() {
        return stops;
    }
}
