package org.learning.collections.Set;
import java.util.*;

public class TreeSetDemo {
    /*
    Used when sorted uniqueness is critical, like maintaining a sorted list of users, event times,
    or scores, and supporting fast range queries.
	•	Common in tasks requiring automatic ordering, such as leaderboard management and scheduling systems.
     */
    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>();

        // Add elements (sorted automatically)
        set.add("Banana");
        set.add("Apple");
        set.add("Mango");
        set.add("Orange");
        set.add("Apple"); // duplicate ignored
        // set.add(null); // ❌ Throws NullPointerException

        System.out.println("Initial TreeSet (sorted order): " + set);

        // Navigation methods
        System.out.println("First: " + set.first());
        System.out.println("Last: " + set.last());
        System.out.println("Higher than 'Banana': " + set.higher("Banana"));
        System.out.println("Lower than 'Mango': " + set.lower("Mango"));

        // Basic methods
        System.out.println("Contains 'Orange'? " + set.contains("Orange"));
        System.out.println("Remove 'Apple': " + set.remove("Apple"));
        System.out.println("After removal: " + set);
        System.out.println("Size: " + set.size());

        // Subset views
        System.out.println("\nHeadSet (before 'Mango'): " + set.headSet("Mango"));
        System.out.println("TailSet (from 'Mango'): " + set.tailSet("Mango"));
        System.out.println("SubSet ('Banana' to 'Orange'): " + set.subSet("Banana", "Orange"));

        // Iterate (sorted order)
        System.out.println("\nIterating in ascending order:");
        for (String fruit : set) {
            System.out.println(fruit);
        }

        System.out.println("\nDescending order:");
        Iterator<String> descIt = set.descendingIterator();
        while (descIt.hasNext()) {
            System.out.println(descIt.next());
        }

        // Clear set
        set.clear();
        System.out.println("After clear(): " + set);
    }
}
