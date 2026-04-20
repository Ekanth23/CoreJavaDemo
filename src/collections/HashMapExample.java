package collections;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/**
 * This class demonstrates the usage of HashMap in Java Collections Framework.
 *
 * HashMap:
 * - Implements Map interface and uses hash table for storage.
 * - Stores data in key-value pairs.
 * - Allows one null key and multiple null values.
 * - Not synchronized (not thread-safe).
 * - Does not maintain insertion order.
 * - Provides constant time performance for basic operations (get, put).
 * - Part of java.util package.
 *
 * Common HashMap methods demonstrated:
 * - put(): Adds key-value pairs
 * - get(): Retrieves value by key
 * - remove(): Removes entry by key
 * - containsKey(): Checks if key exists
 * - containsValue(): Checks if value exists
 * - size(): Returns number of entries
 * - isEmpty(): Checks if map is empty
 * - entrySet(): Returns set of entries for iteration
 */
public class HashMapExample {
    // HashMap is a class in java.util package, it is used to store the data in key-value pair, it is based on the hash code of the key, it is not synchronized, it allows null key and null value, it does not maintain the order of the elements, it provides constant time performance for basic operations like get and put, it is part of the Java
    // Collections Framework and is available in the java.util package.

    public static void main(String[] args) {
        // Creating a HashMap with Integer keys and String values
        java.util.HashMap<Integer, String> hm = new java.util.HashMap<>();

        // Adding key-value pairs to the HashMap
        hm.put(1, "Ekanth");
        hm.put(2, "Sam");
        hm.put(3, "kam");
        hm.put(4, "java");
        System.out.println(hm); // Prints the entire map

        // Updating value for existing key (overwrites previous value)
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

        // Checking if map is empty
        System.out.println(hm.isEmpty());

        // Iterating through the HashMap using entrySet
        System.out.println("iterating the elements in the hashmap using entryset");
        Set<Map.Entry<Integer, String>> set = hm.entrySet();
        for (Map.Entry<Integer, String> e : set) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
