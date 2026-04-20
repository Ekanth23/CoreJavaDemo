package core;

/**
 * This class demonstrates Inheritance and the 'super' keyword in Java.
 *
 * OOP Concept: Inheritance
 * - Mechanism where one class acquires properties and behaviors of another class.
 * - Promotes code reusability and establishes relationship between classes.
 * - Child class inherits from parent class using 'extends' keyword.
 * - Child class can add new features or override inherited methods.
 *
 * Super Keyword:
 * - Used to refer to immediate parent class object.
 * - Can access parent class variables, methods, and constructors.
 * - Must be the first statement in constructor if used.
 * - Helps in method overriding and accessing hidden members.
 *
 * This example shows:
 * - Extending a parent class
 * - Using super() to call parent constructor
 * - Accessing parent class variables with super
 * - Method overriding and calling parent method
 */
public class SuperChild extends core.SuperParent {
    String name = "Ekanth lingam"; // Instance variable (hides parent variable)

    // super keyword is used to call variable, method and constructor of parent class

    // Constructor
    public SuperChild() {
        // super() must be the first statement in constructor
        super(); // Calls parent class constructor
        System.out.println("I am from child class constructor");
    }

    // Method to demonstrate super for variables
    public void getStringData() {
        System.out.println(name); // Child class variable
        System.out.println("Super class variable value is:");
        System.out.println(super.name); // Parent class variable
    }

    // Method overriding
    public void getData() {
        // super keyword is used to call the parent class method
        super.getData(); // Calls parent class getData()
        System.out.println("I am from child class"); // Additional child functionality
    }

    public static void main(String[] args) {
        // Creating child class object
        SuperChild sc = new SuperChild();
        sc.getStringData(); // Demonstrates variable access
        sc.getData();       // Demonstrates method overriding
    }
}
