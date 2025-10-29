package org.learning.collections.Map;

import java.util.*;

public class HashMapDemo {
    /*
    Optimal for fast lookups with unique keys, such as mapping usernames to profiles,
    product codes to price, and storing configuration settings.
	•	Utilized when order is not important and nulls are permitted
     */
    public static void main(String[] args) {

        // 1️⃣ Create and initialize HashMap
        HashMap<Integer, String> employees = new HashMap<>();
        employees.put(101, "Alpha");
        employees.put(102, "Bravo");
        employees.put(103, "Charlie");
        employees.put(104, "Delta");
        employees.put(105, "Echo");
        employees.putIfAbsent(106, "Foxtrot"); // adds only if key not present
        System.out.println("Initial HashMap: " + employees);

        // 2️⃣ Basic info
        System.out.println("Is Empty? " + employees.isEmpty());
        System.out.println("Size: " + employees.size());
        System.out.println("Contains key 103? " + employees.containsKey(103));
        System.out.println("Contains value 'Echo'? " + employees.containsValue("Echo"));

        // 3️⃣ Access values
        System.out.println("Value for key 104: " + employees.get(104));
        System.out.println("Value for non-existing key (using getOrDefault): " +
                employees.getOrDefault(110, "Not Found"));

        // 4️⃣ Modify entries
        employees.replace(105, "Echo", "Eagle"); // conditional replace
        employees.put(104, "Gopal"); // overwrite existing
        System.out.println("After modification: " + employees);

        // 5️⃣ Remove entries
        employees.remove(106); // remove by key
        employees.remove(102, "Bravo"); // conditional remove
        System.out.println("After removals: " + employees);

        // 6️⃣ Iteration methods
        System.out.println("\nIterating using entrySet:");
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println("Key=" + entry.getKey() + ", Value=" + entry.getValue());
        }

        System.out.println("\nIterating using keySet:");
        for (Integer key : employees.keySet()) {
            System.out.println("Key: " + key);
        }

        System.out.println("\nIterating using values:");
        for (String value : employees.values()) {
            System.out.println("Value: " + value);
        }

        System.out.println("\nIterating using forEach (lambda):");
        employees.forEach((k, v) -> System.out.println(k + " -> " + v));

        // 7️⃣ Advanced Map methods
        employees.compute(101, (k, v) -> v + " Updated");
        employees.computeIfAbsent(107, k -> "NewJoiner");
        employees.computeIfPresent(103, (k, v) -> v.toUpperCase());
        employees.merge(108, "MergedEmp", (oldVal, newVal) -> oldVal + "_" + newVal);
        System.out.println("\nAfter compute/merge operations: " + employees);

        // 8️⃣ View Collections
        Set<Integer> keys = employees.keySet();
        Collection<String> values = employees.values();
        Set<Map.Entry<Integer, String>> entries = employees.entrySet();

        System.out.println("\nKeys: " + keys);
        System.out.println("Values: " + values);
        System.out.println("Entries: " + entries);

        // 9️⃣ Convert to TreeMap or LinkedHashMap
        TreeMap<Integer, String> sortedMap = new TreeMap<>(employees);
        System.out.println("\nTreeMap (sorted by keys): " + sortedMap);

        LinkedHashMap<Integer, String> linkedMap = new LinkedHashMap<>(employees);
        System.out.println("LinkedHashMap (insertion order): " + linkedMap);

        // 🔟 Cloning and clearing
        @SuppressWarnings("unchecked")
        HashMap<Integer, String> clone = (HashMap<Integer, String>) employees.clone();
        System.out.println("\nCloned map: " + clone);

        employees.clear();
        System.out.println("After clear() - employees: " + employees);
    }
}

