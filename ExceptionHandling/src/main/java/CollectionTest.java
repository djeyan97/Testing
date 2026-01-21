import java.util.*;

public class CollectionTest {


    public static void main(String[] args) {

        // List interface with ArrayList implementation
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Apple"); // Duplicates allowed
        System.out.println("List: " + list);

        // Set interface with HashSet implementation
        Set<String> set = new HashSet<>();
        set.add("Car");
        set.add("Bike");
        set.add("Car"); // Duplicate ignored
        System.out.println("Set: " + set);

        // Map interface with HashMap implementation
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "John");
        map.put(102, "Doe");
        map.put(101, "Alice");
        System.out.println("Map: " + map);
    }

}
