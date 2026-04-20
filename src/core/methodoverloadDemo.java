package core;

/**
 * This class demonstrates Method Overloading in Java.
 *
 * Method Overloading:
 * - Feature allowing a class to have multiple methods with the same name.
 * - Methods must differ in parameter list (number, type, or order of parameters).
 * - Return type alone is not sufficient to overload methods.
 * - Also known as Compile-time Polymorphism or Static Polymorphism.
 * - Compiler determines which method to call based on arguments.
 *
 * OOP Concept: Polymorphism
 * - Allows methods to behave differently based on input parameters.
 * - Improves code readability and reusability.
 * - Same method name can perform different operations.
 *
 * This example shows:
 * - Overloading with different parameter types
 * - Overloading with different number of parameters
 * - Method calls with different arguments
 */
public class methodoverloadDemo {
    // Method overloading is a feature in Java that allows a class to have more than one method
    // with the same name, as long as their parameter lists are different.
    // This is also known as compile-time polymorphism.
    // The compiler determines which method to call based on the number and type of arguments
    // passed to the method.

    /**
     * Overloaded method with int parameter.
     */
    public void getData(int a) {
        System.out.println("Integer value is: " + a);
    }

    /**
     * Overloaded method with String parameter.
     */
    public void getData(String a) {
        System.out.println("String value is: " + a);
    }

    /**
     * Overloaded method with two int parameters.
     */
    public void getData(int a, int b) {
        System.out.println("Sum of two integer values is: " + (a + b));
    }

    public static void main(String[] args) {
        // Creating an object of methodoverloadDemo
        methodoverloadDemo obj = new methodoverloadDemo();

        // Calling overloaded methods with different parameters
        obj.getData(10);        // Calls getData(int)
        obj.getData("Hello");   // Calls getData(String)
        obj.getData(5, 15);     // Calls getData(int, int)
    }
}
