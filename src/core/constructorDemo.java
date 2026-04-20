package core;

/**
 * This class demonstrates different types of constructors in Java.
 *
 * Constructors in Java:
 * - Special methods used to initialize objects.
 * - Same name as the class.
 * - No return type, not even void.
 * - Called automatically when object is created using 'new' keyword.
 * - Can be overloaded (multiple constructors with different parameters).
 * - Types: Default (no parameters), Parameterized (with parameters).
 *
 * OOP Concept: Encapsulation
 * - Constructors help in encapsulating object initialization logic.
 * - Instance variables are initialized through constructors.
 *
 * This example shows:
 * - Default constructor
 * - Parameterized constructors
 * - Constructor overloading
 * - Constructor chaining (implicit super() call)
 */
public class constructorDemo {
    // constructor is a special method which is used to initialize the object of the class
    // constructor name should be same as class name
    // constructor does not have return type
    // constructor is called when we create an object of the class
    // constructor can be overloaded
    // constructor can be default or parameterized

    // Default constructor = implicit constructor
    public constructorDemo() {
        System.out.println("This is default constructor");
    }

    // Parameterized constructor = explicit constructor
    public constructorDemo(int a, int b) {
        System.out.println("This is parameterized constructor");
    }

    // Another parameterized constructor (overloading)
    constructorDemo(String name) {
        System.out.println("This is parameterized constructor with string argument: " + name);
    }

    // Regular method
    public void getData() {
        System.out.println("I am the method");
    }

    public static void main(String[] args) {
        // Creating objects using different constructors
        constructorDemo cd = new constructorDemo(); // Calls default constructor
        constructorDemo cd1 = new constructorDemo(2, 4); // Calls parameterized constructor
        constructorDemo cd2 = new constructorDemo("John"); // Calls string parameterized constructor
    }
}
