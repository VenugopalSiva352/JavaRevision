package org.learning.collections.Map;

import java.util.*;

public class LinkedHashMapDemo {
    /*
    Best when predictable iteration order is required, like implementing access-order caches (LRU),
     history tracking, or storing keyed data that needs to be serialized in insertion order.
	•	Used for maintaining session data, and navigation in apps
     */
    public static void main(String[] args) {

        // 1️⃣ Create a LinkedHashMap (insertion-order)
        LinkedHashMap<Integer, String> employees = new LinkedHashMap<>();
        employees.put(101, "Alpha");
        employees.put(102, "Bravo");
        employees.put(103, "Charlie");
        employees.put(104, "Delta");
        employees.putIfAbsent(105, "Echo"); // only adds if key absent
        System.out.println("Initial LinkedHashMap: " + employees);

        // 2️⃣ Basic Info
        System.out.println("Is Empty? " + employees.isEmpty());
        System.out.println("Size: " + employees.size());
        System.out.println("Contains key 103? " + employees.containsKey(103));
        System.out.println("Contains value 'Echo'? " + employees.containsValue("Echo"));

        // 3️⃣ Access operations
        System.out.println("Get value for key 104: " + employees.get(104));
        System.out.println("Get or Default for 999: " + employees.getOrDefault(999, "Not Found"));

        // 4️⃣ Modify entries
        employees.put(104, "Gopal"); // replaces old value
        employees.replace(105, "Echo", "Eagle");
        employees.replace(103, "Charlie");
        System.out.println("After modifications: " + employees);

        // 5️⃣ Remove entries
        employees.remove(102);
        employees.remove(105, "Eagle"); // conditional remove
        System.out.println("After removals: " + employees);

        // 6️⃣ Iteration (Insertion order is preserved)
        System.out.println("\nIterating using entrySet():");
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nIterating using forEach():");
        employees.forEach((k, v) -> System.out.println("Key=" + k + ", Value=" + v));

        // 7️⃣ Advanced methods
        employees.computeIfAbsent(106, k -> "NewJoiner");
        employees.computeIfPresent(101, (k, v) -> v + " Updated");
        employees.merge(107, "MergedEmp", (oldVal, newVal) -> oldVal + "_" + newVal);
        System.out.println("\nAfter compute/merge operations: " + employees);

        // 8️⃣ View collections
        System.out.println("\nKeySet: " + employees.keySet());
        System.out.println("Values: " + employees.values());
        System.out.println("EntrySet: " + employees.entrySet());

        // 9️⃣ Cloning and clearing
        @SuppressWarnings("unchecked")
        LinkedHashMap<Integer, String> cloned = (LinkedHashMap<Integer, String>) employees.clone();
        System.out.println("\nCloned LinkedHashMap: " + cloned);
        employees.clear();
        System.out.println("After clear() - employees: " + employees);

        // 🔟 Access-order LinkedHashMap (like an LRU cache)
        System.out.println("\n--- Access-order LinkedHashMap (LRU-style) ---");
        LinkedHashMap<Integer, String> accessOrderMap = new LinkedHashMap<>(16, 0.75f, true);
        accessOrderMap.put(1, "One");
        accessOrderMap.put(2, "Two");
        accessOrderMap.put(3, "Three");
        accessOrderMap.put(4, "Four");

        System.out.println("Before access: " + accessOrderMap);
        // Access some elements to change order
        accessOrderMap.get(2);
        accessOrderMap.get(4);
        System.out.println("After accessing keys 2 & 4: " + accessOrderMap);

        // Optional: Implement simple LRU eviction (using removeEldestEntry)
        LinkedHashMap<Integer, String> lruCache = new LinkedHashMap<>(3, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3; // keep max 3 entries
            }
        };

        lruCache.put(1, "A");
        lruCache.put(2, "B");
        lruCache.put(3, "C");
        lruCache.get(1); // Access 1 (so it’s most recent)
        lruCache.put(4, "D"); // This will evict key=2
        System.out.println("LRU Cache after insertions: " + lruCache);
    }
}
