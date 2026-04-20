package core;

/**
 * This class demonstrates the 'this' keyword in Java.
 *
 * This Keyword:
 * - Refers to the current instance of the class.
 * - Used to differentiate between instance variables and local variables.
 * - Can access current class variables, methods, and constructors.
 * - Must be the first statement in constructor if used to call another constructor.
 * - Cannot be used in static methods.
 *
 * OOP Concept: Encapsulation
 * - Helps in accessing instance members within the class.
 * - Enables method chaining and constructor chaining.
 *
 * This example shows:
 * - Using 'this' to access instance variables
 * - Differentiating local and instance variables
 * - Method calls within the class
 */
public class ThisDemo {
    int a = 10; // Instance variable

    public void getData() {
        // this keyword is used to call the current class variable, method and constructor
        // this keyword is used to differentiate the local variable and instance variable
        // this keyword should be the first statement in the constructor
        // this keyword is used to call the current class method

        int a = 30; // Local variable (hides instance variable)
        int b = a + this.a; // Using both local and instance variables
        System.out.println("print the local and global variable together" + b);
        System.out.println(a);     // Prints local variable
        System.out.println(this.a); // Prints instance variable using 'this'
        System.out.println("I am from getData method");
    }

    public static void main(String[] args) {
        // Creating object and calling method
        ThisDemo td = new ThisDemo();
        td.getData();
    }
}
