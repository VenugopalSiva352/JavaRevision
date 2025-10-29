package org.learning.collections.Map;

import java.util.*;

public class TreeMapDemo {
    /*
    Suited for sorted key management, like keeping time-ordered events, dictionary-like structures, or composite range queries.
	•	Ideal for financial/time series data, address books, or log management by key
     */
    public static void main(String[] args) {

        // 1️⃣ Create TreeMap (natural ordering of keys)
        TreeMap<Integer, String> employees = new TreeMap<>();
        employees.put(104, "Delta");
        employees.put(101, "Alpha");
        employees.put(105, "Echo");
        employees.put(103, "Charlie");
        employees.put(102, "Bravo");

        System.out.println("Initial TreeMap (sorted by key): " + employees);

        // 2️⃣ Basic info
        System.out.println("Is Empty? " + employees.isEmpty());
        System.out.println("Size: " + employees.size());
        System.out.println("Contains key 103? " + employees.containsKey(103));
        System.out.println("Contains value 'Echo'? " + employees.containsValue("Echo"));

        // 3️⃣ Access operations
        System.out.println("Value for key 104: " + employees.get(104));
        System.out.println("Value for missing key: " + employees.getOrDefault(999, "Not Found"));

        // 4️⃣ NavigableMap features
        System.out.println("\n--- NavigableMap Methods ---");
        System.out.println("First Key: " + employees.firstKey());
        System.out.println("Last Key: " + employees.lastKey());
        System.out.println("Lower Key (less than 103): " + employees.lowerKey(103));
        System.out.println("Higher Key (greater than 103): " + employees.higherKey(103));
        System.out.println("Ceiling Key (>=103): " + employees.ceilingKey(103));
        System.out.println("Floor Key (<=103): " + employees.floorKey(103));

        System.out.println("HeadMap (<103): " + employees.headMap(103));
        System.out.println("TailMap (>=103): " + employees.tailMap(103));
        System.out.println("SubMap (102..105): " + employees.subMap(102, true, 105, true));
        System.out.println("Descending Map: " + employees.descendingMap());

        // 5️⃣ Modify entries
        employees.put(106, "Foxtrot");
        employees.replace(105, "Echo", "Eagle");
        employees.putIfAbsent(107, "NewJoiner");
        System.out.println("\nAfter modification: " + employees);

        // 6️⃣ Remove entries
        employees.remove(102);
        employees.remove(105, "Eagle");
        System.out.println("After removals: " + employees);

        // 7️⃣ Iteration
        System.out.println("\nIterating using entrySet (ascending order):");
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nIterating using descendingMap (reverse order):");
        for (Map.Entry<Integer, String> entry : employees.descendingMap().entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // 8️⃣ Functional map methods
        employees.computeIfAbsent(108, k -> "Hired");
        employees.computeIfPresent(103, (k, v) -> v.toUpperCase());
        employees.merge(109, "MergeNew", (oldVal, newVal) -> oldVal + "_" + newVal);
        System.out.println("\nAfter compute/merge operations: " + employees);

        // 9️⃣ View collections
        System.out.println("\nKeySet: " + employees.keySet());
        System.out.println("Values: " + employees.values());
        System.out.println("EntrySet: " + employees.entrySet());

        // 🔟 Cloning and clearing
        @SuppressWarnings("unchecked")
        TreeMap<Integer, String> cloned = (TreeMap<Integer, String>) employees.clone();
        System.out.println("\nCloned TreeMap: " + cloned);

        employees.clear();
        System.out.println("After clear() - employees: " + employees);

        // 1️⃣1️⃣ Custom comparator example
        TreeMap<Integer, String> reverseOrderMap = new TreeMap<>(Comparator.reverseOrder());
        reverseOrderMap.put(1, "A");
        reverseOrderMap.put(2, "B");
        reverseOrderMap.put(3, "C");
        System.out.println("\nCustom Comparator (Descending Order): " + reverseOrderMap);

        // 1️⃣2️⃣ TreeMap with String keys (lexicographical order)
        TreeMap<String, Integer> countryCodes = new TreeMap<>();
        countryCodes.put("India", 91);
        countryCodes.put("Australia", 61);
        countryCodes.put("UK", 44);
        countryCodes.put("Canada", 1);
        System.out.println("TreeMap with String keys (lexicographic): " + countryCodes);
    }
}
