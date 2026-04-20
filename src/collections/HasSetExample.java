package collections;

/**
 * This class demonstrates the usage of HashSet in Java Collections Framework.
 *
 * HashSet:
 * - Implements Set interface and uses hash table for storage.
 * - Does not allow duplicate elements.
 * - Does not maintain insertion order.
 * - Allows null values (only one).
 * - Not synchronized (not thread-safe).
 * - Provides constant time performance for basic operations (add, remove, contains).
 * - Part of java.util package.
 *
 * Common HashSet methods demonstrated:
 * - add(): Adds elements to the set
 * - remove(): Removes specified element
 * - contains(): Checks if element exists
 * - size(): Returns number of elements
 * - isEmpty(): Checks if set is empty
 * - iterator(): Returns iterator for traversal
 */
public class HasSetExample {
    // Hashset, treeset, linkedhashset are the implementation of set interface
    // does not allow duplicate elements, it does not maintain any order of the elements, it is not synchronized, it allows null values, it provides constant time performance for basic operations like add, remove, contains and size, it is part of the java.util package
    // HashSet is a collection class that implements the Set interface and uses a hash table for storage. It does not allow duplicate elements and does not maintain any order of the elements.
    // HashSet is not synchronized, which means it is not thread-safe. If multiple threads access a HashSet concurrently, it must be synchronized externally.
    // HashSet allows null values, but only one null value can be added to the set.
    // HashSet provides constant time performance for basic operations like add, remove, contains, and size, assuming the hash function disperses the elements properly among the buckets.
    // HashSet does not maintain any order of the elements, so the order of the elements in the set may change over time as elements are added or removed.
    // HashSet is part of the Java Collections Framework and is available in the java.util package.

    public static void main(String[] args) {
        // Creating a HashSet of Strings
        java.util.HashSet<String> hs = new java.util.HashSet<>();

        // Adding elements to the HashSet
        hs.add("USA");
        hs.add("UK");
        hs.add("India");
        hs.add("Pakistan");
        System.out.println(hs); // Prints the set (order may vary)

        // Attempting to add duplicate element (will be ignored)
        hs.add("Pakistan");
        System.out.println(hs); // No change

        // Removing an element
        hs.remove("Pakistan");
        System.out.println(hs);

        // Checking if element exists
        System.out.println(hs.contains("java"));

        // Getting number of elements
        System.out.println(hs.size());

        // Checking if set is empty
        System.out.println(hs.isEmpty());

        // Iterating through the HashSet
        System.out.println("iterating the elements in the hashset");
        // Iterator is used to traverse the elements in the collection,
        // it is part of the java.util package,
        // it is an interface that provides methods to traverse the elements in the collection,
        // it has three methods hasNext(), next() and remove()
        java.util.Iterator<String> it = hs.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
