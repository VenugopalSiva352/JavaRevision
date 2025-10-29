package org.learning.collections.Set;
import java.util.*;

public class HashSetDemo {
    /*
    Useful when uniqueness is needed but ordering is irrelevant, such as storing unique user IDs, tags,
     or object references for fast membership checks.
	•	Ideal for filtering duplicates from large data or tracking “seen” objects in algorithms
     */
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();

        // Add elements
        set.add("Banana");
        set.add("Apple");
        set.add("Mango");
        set.add("Orange");
        set.add("Apple"); // duplicate ignored
        //set.add(null); // allowed in HashSet

        System.out.println("Initial HashSet: " + set);
        System.out.println("Contains 'Apple'? " + set.contains("Apple"));
        System.out.println("Remove 'Mango': " + set.remove("Mango"));
        System.out.println("After removal: " + set);
        System.out.println("Is empty? " + set.isEmpty());
        System.out.println("Size: " + set.size());

        // Iterate (order not guaranteed)
        System.out.println("\nIterating using Iterator:");
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // Convert to array
        Object[] arr = set.toArray();
        System.out.println("\nConverted to array: " + Arrays.toString(arr));

        // Remove all or retain some
        set.add("Pineapple");
        System.out.println(set);
        set.retainAll(Set.of("Apple","Orange"));
        System.out.println("After retainAll: " + set);

        set.clear();
        System.out.println("After clear(): " + set);
    }
}
