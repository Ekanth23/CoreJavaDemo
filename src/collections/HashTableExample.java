package collections;

import java.util.Map;
import java.util.Set;

/**
 * This class demonstrates the usage of Hashtable in Java Collections Framework.
 *
 * Hashtable:
 * - Implements Map interface and uses hash table for storage.
 * - Stores data in key-value pairs.
 * - Synchronized (thread-safe), but slower than HashMap.
 * - Does not allow null keys or null values.
 * - Does not maintain insertion order.
 * - Provides constant time performance for basic operations (get, put).
 * - Legacy class, part of java.util package since Java 1.0.
 * - Thread-safe version of HashMap.
 *
 * Note: Iterator is not safe for Hashtable due to synchronization.
 * Use Enumeration for safe traversal in multi-threaded environments.
 *
 * Common Hashtable methods demonstrated:
 * - put(): Adds key-value pairs
 * - get(): Retrieves value by key
 * - remove(): Removes entry by key
 * - containsKey(): Checks if key exists
 * - containsValue(): Checks if value exists
 * - size(): Returns number of entries
 * - isEmpty(): Checks if table is empty
 * - entrySet(): Returns set of entries for iteration
 */
public class HashTableExample {
    // HashTable is a class in java.util package, it is used to store the data in key-value pair, it is based on the hash code of the key, it is synchronized, it does not allow null key and null value, it does not maintain the order of the elements, it provides constant time performance for basic operations like get and put, it is part of the Java Collections Framework and is available in the java.util package.
    // thread safe, it is synchronized, it does not allow null key and null value, it does not maintain the order of the elements, it provides constant time performance for basic operations like get and put, it is part of the Java Collections Framework and is available in the java.util package.
    // iterator will not work in hashtable because it is synchronized, it will throw ConcurrentModificationException,
    // we can use Enumeration to traverse the elements in the hashtable, it is part of the java.util package, it is an interface that provides methods to traverse the elements in the collection, it has two methods hasMoreElements() and nextElement()

    public static void main(String[] args) {
        // Creating a Hashtable with Integer keys and String values
        java.util.Hashtable<Integer, String> hm = new java.util.Hashtable<>();

        // Adding key-value pairs to the Hashtable
        hm.put(1, "Ekanth");
        hm.put(2, "Sam");
        hm.put(3, "kam");
        hm.put(4, ""); // Empty string, not null
        System.out.println(hm); // Prints the entire table

        // Updating value for existing key
        hm.put(2, "samantha");
        System.out.println(hm);

        // Removing entry by key
        hm.remove(3);
        System.out.println(hm);

        // Retrieving value by key
        System.out.println(hm.get(1));

        // Checking if key exists
        System.out.println(hm.containsKey(2));

        // Checking if value exists
        System.out.println(hm.containsValue("java"));

        // Getting number of entries
        System.out.println(hm.size());

        // Checking if table is empty
        System.out.println(hm.isEmpty());

        // Iterating through the Hashtable using entrySet
        // Note: In real multi-threaded scenarios, use Enumeration instead
        System.out.println("iterating the elements in the hashtable using entryset");
        Set<Map.Entry<Integer, String>> set = hm.entrySet();
        for (Map.Entry<Integer, String> e : set) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
