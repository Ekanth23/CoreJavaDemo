package collections;

import java.util.ArrayList;

/**
 * This class demonstrates the usage of ArrayList in Java Collections Framework.
 *
 * ArrayList:
 * - Implements the List interface and uses a dynamic array for storage.
 * - Allows duplicate values and maintains insertion order.
 * - Not synchronized (not thread-safe).
 * - Provides random access to elements.
 * - Can grow and shrink dynamically as elements are added or removed.
 * - Part of java.util package.
 *
 * Common ArrayList methods demonstrated:
 * - add(): Adds elements to the list
 * - remove(): Removes elements by index
 * - set(): Replaces element at specified index
 * - get(): Retrieves element at specified index
 * - contains(): Checks if element exists
 * - size(): Returns number of elements
 * - indexOf(): Returns index of first occurrence
 * - isEmpty(): Checks if list is empty
 */
public class ArrayListExample {
    // ArrayList, LinkedList, vector classes implements the List interface,
    // it is a resizable array, it is part of the java.util package
    // ArrayList is a resizable array, it is part of the java.util package,
    // it is a class that implements the List interface
    // ArrayList allows duplicate values, it maintains the insertion order,
    // it is not synchronized, it allows random access
    // ArrayList can be used to store any type of data, it can be used to store objects of any class
    // ArrayList is a dynamic array, it can grow and shrink in size dynamically
    // ArrayList is implemented as a resizable array, it uses an array to store the elements,
    // when the array is full, it creates a new array with double the size and copies the old elements to the new array

    public static void main(String[] args) {
        // Creating an ArrayList of Strings
        ArrayList<String> a = new ArrayList<>();

        // Adding elements to the ArrayList
        a.add("Ekanth");
        a.add("Sam");
        a.add("kam");
        a.add("java");
        System.out.println(a); // Prints the entire list

        // Adding element at specific index
        a.add(2, "lingam");
        System.out.println(a);

        // Removing element at index 3
        a.remove(3);
        System.out.println(a);

        // Replacing element at index 1
        a.set(1, "samantha");
        // set method is used to replace the element at the specified index with the specified element
        System.out.println(a);

        // Getting element at index 2
        // get method is used to return the element at the specified index
        System.out.println("get method: " + a.get(2));

        // Checking if element exists
        System.out.println(a.contains("contains method: " + "java"));
        // contains method is used to check whether the specified element is present in the list or not

        // Getting size of the list
        System.out.println("size method: " + a.size());

        // Finding index of element
        // indexOf method is used to return the index of the first occurrence of the specified element in the list, it returns -1 if the element is not found
        System.out.println(a.indexOf("indexOf method" + "lingam"));

        // Checking if list is empty
        // isEmpty method is used to check whether the list is empty or not, it returns true if the list is empty, otherwise it returns false
        System.out.println("is empty method: " + a.isEmpty());
    }
}
