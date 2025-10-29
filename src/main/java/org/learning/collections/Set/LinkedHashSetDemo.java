package org.learning.collections.Set;
import java.util.*;

public class LinkedHashSetDemo {
    public static void main(String[] args) {
        LinkedHashSet<String> set = new LinkedHashSet<>();

        // Add elements
        set.add("Banana");
        set.add("Apple");
        set.add("Mango");
        set.add("Orange");
        set.add("Apple"); // duplicate ignored
        //set.add(null); // allowed

        System.out.println("Initial LinkedHashSet (insertion order preserved): " + set);

        // Basic operations
        System.out.println("Contains 'Mango'? " + set.contains("Mango"));
        System.out.println("Remove 'Banana': " + set.remove("Banana"));
        System.out.println("After removal: " + set);
        System.out.println("Size: " + set.size());
        System.out.println("Is empty? " + set.isEmpty());

        // Iterate (insertion order maintained)
        System.out.println("\nIterating using enhanced for loop:");
        for (String fruit : set) {
            System.out.println(fruit);
        }

        // Convert to list
        List<String> list = new ArrayList<>(set);
        System.out.println("\nConverted to List: " + list);

        // Remove and retain operations
        set.add("Pineapple");
        set.add("Kiwi");
        System.out.println("Before retainAll: " + set);
        set.retainAll(List.of("Apple", "Orange", "Kiwi"));
        System.out.println("After retainAll: " + set);

        set.clear();
        System.out.println("After clear(): " + set);
    }
}
