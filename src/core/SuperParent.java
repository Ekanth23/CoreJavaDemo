package core;

/**
 * This class serves as a parent class for demonstrating Inheritance.
 *
 * OOP Concept: Inheritance
 * - This class provides properties and methods that can be inherited by child classes.
 * - Child classes can extend this class to acquire its features.
 * - Demonstrates the base class in an inheritance hierarchy.
 */
public class SuperParent {
    String name = "Ekanth"; // Instance variable available to child classes

    // Method that can be inherited or overridden by child classes
    public void getData() {
        System.out.println("I am from parent class");
    }
}
