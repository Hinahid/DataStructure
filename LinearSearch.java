
package busrout;

public class LinearSearch {

    public static BusStop search(
        BusStop[] stops, int count, String name) {

        for (int i = 0; i < count; i++) {

            if (stops[i].stopName.equalsIgnoreCase(name)) {
                return stops[i];
            }
        }

        return null;
    }
}
