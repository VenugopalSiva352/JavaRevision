package org.learning.collections.List;

import java.util.*;

public class LinkedListDemo {
    /*
    Suited for scenarios where frequent insertion and deletion occur at unpredictable positions (start, middle, or end),
    like implementing stacks, queues, or efficient FIFO buffers.
	•	Used in undo operations, playlist management, or real-time event pipelines
     */
    public static void main(String[] args) {
        LinkedList<String> names = getNames();

        System.out.println("Initial List: " + names);

        // Basic info
        System.out.println("Is list empty? " + names.isEmpty());
        System.out.println("Size: " + names.size());

        // Element Access
        System.out.println("First Element: " + names.getFirst());
        System.out.println("Last Element: " + names.getLast());
        System.out.println("Element at index 2: " + names.get(2));

        // Modification
        System.out.println("Replaced element at index 3: " + names.set(3, "Gopal"));
        System.out.println("Contains 'Gopal'? " + names.contains("Gopal"));
        System.out.println("After modification: " + names);

        // Add operations
        names.addFirst("Zara");
        names.addLast("Manoj");
        names.add(2, "David");
        System.out.println("After adding elements: " + names);

        // Stack behavior
        names.push("StackTop"); // same as addFirst()
        System.out.println("After push (StackTop): " + names);
        System.out.println("Popped element: " + names.pop()); // removes first element
        System.out.println("After pop: " + names);

        // Queue behavior
        names.offer("QueueElement"); // adds at the end
        System.out.println("After offer: " + names);
        System.out.println("Peek (head): " + names.peek()); // gets head but doesn’t remove
        System.out.println("Polled element (head removed): " + names.poll());
        System.out.println("After poll: " + names);

        // Iteration
        System.out.println("\nIterating forward using ListIterator:");
        ListIterator<String> iterator = names.listIterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("\nIterating backward using ListIterator:");
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }

        // Bulk operations
        LinkedList<String> moreNames = new LinkedList<>(List.of("Syam", "Sundar", "Siva"));
        names.addAll(moreNames);
        System.out.println("\nAfter adding another list: " + names);

        names.retainAll(List.of("Bravo", "Charlie", "Sundar")); // keeps only specific elements
        System.out.println("After retainAll(): " + names);
    }
    private static LinkedList<String> getNames(){
        LinkedList<String> names=new LinkedList<>();
        names.add("Alpha");
        names.add("Bravo");
        names.add("Charlie");
        names.add("Bran");
        return names;
    }
}


