package core;

/**
 * This class demonstrates the usage of the 'final' keyword in Java.
 *
 * Final Keyword:
 * - Used to restrict modifications.
 * - Can be applied to variables, methods, and classes.
 * - Final variables: Cannot be reassigned after initialization.
 * - Final methods: Cannot be overridden by subclasses.
 * - Final classes: Cannot be extended (inherited).
 *
 * Types of Final Variables:
 * - Instance variables: Must be initialized at declaration or in constructor.
 * - Static variables: Can be initialized at declaration.
 * - Local variables: Can be declared final within methods.
 *
 * OOP Concept: Encapsulation
 * - Final variables help in creating immutable data.
 * - Prevents accidental changes to important constants.
 *
 * This example shows:
 * - Final instance variables
 * - Final static variables
 * - Accessing final variables
 */
public class FinalDemo {
    // final keyword is used to restrict the actions
    // final keyword is used to declare a constant variable, it is used to prevent the variable from being modified
    // final variable should be initialized at the time of declaration or in the constructor, it cannot be left uninitialized

    // Final instance variables
    final int a = 11;
    final String name = "Ekanth";

    // Final static variable
    final static String cityname = "Bangalore";

    public static void main(String[] args) {
        // Creating an object of FinalDemo
        FinalDemo fd = new FinalDemo();

        // Accessing final instance variables
        System.out.println(fd.a);
        System.out.println(fd.name);

        // Accessing final static variable (using class name)
        System.out.println(FinalDemo.cityname);
    }
}
