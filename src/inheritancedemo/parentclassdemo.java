package inheritancedemo;

/**
 * This class serves as a parent class for demonstrating Inheritance.
 *
 * OOP Concept: Inheritance
 * - This class provides properties and methods that can be inherited by child classes.
 * - Represents a generic vehicle with common features.
 * - Child classes can extend this class and add specific features or override methods.
 */
public class parentclassdemo {
    String color = "red"; // Instance variable inherited by child classes

    // Methods that can be inherited or overridden
    public void gear() {
        System.out.println("gear code is implemented in parent class");
    }

    public void breaks() {
        System.out.println("break code is implemented");
    }

    public void light() {
        System.out.println("light code is implemented");
    }

    public static void main(String[] args) {
        // Empty main method
    }
}
