package arraydemo;

/**
 * This class demonstrates the basics of arrays in Java.
 *
 * Arrays in Java:
 * - Arrays are containers that hold multiple values of the same data type.
 * - They are fixed-size data structures.
 * - Arrays are objects in Java and are created using the 'new' keyword.
 * - Array elements are accessed using index (starting from 0).
 *
 * This example shows:
 * - Declaration and instantiation of arrays
 * - Initialization of array elements
 * - Iterating through arrays using for loops
 * - Array literals for direct initialization
 */
public class BasicofArray {
    public static void main(String[] args) {
        // Comments explaining array concepts
        // A container which can hold multiple values of same data type is called array
        // Array is a collection of similar data type
        // Array is a data structure which can hold fixed number of values of same data type
        // 'new' keyword is used to create array by allocating memory to it

        // Declaration and instantiation of array
        int a[] = new int[5]; // Creates an array of size 5, all elements initialized to 0
        // int a[]=new int[]{10,20,30,40,50}; // Alternative: declaration, instantiation and initialization
        // a[] holds the reference of array and new keyword is used to create array by allocating memory to it

        // Initialization of array elements
        a[0] = 10;
        a[1] = 20;
        a[2] = 30;
        a[3] = 40;
        a[4] = 50;

        // Printing array elements using for loop
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

        // Alternative way to print (commented out)
        // System.out.println(a[0]);
        // System.out.println(a[1]);
        // System.out.println(a[2]);
        // System.out.println(a[3]);
        // System.out.println(a[4]);

        // Array literal: declaration, instantiation and initialization in one line
        int b[] = {60, 70, 80, 90, 100}; // Direct initialization

        // Printing array b elements
        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]);
        }
    }
}
