package inheritancedemo;

/**
 * This class demonstrates Inheritance and Method Overriding in Java.
 *
 * OOP Concept: Inheritance
 * - Child class inherits properties and methods from parent class.
 * - Promotes code reusability and establishes IS-A relationship.
 * - Child class can add new methods or override inherited methods.
 *
 * Method Overriding:
 * - Runtime Polymorphism.
 * - Same method signature in parent and child classes.
 * - Child class provides specific implementation.
 * - @Override annotation is optional but recommended.
 * - Cannot override static, final, or private methods.
 *
 * This example shows:
 * - Extending parent class
 * - Adding new methods
 * - Overriding inherited methods
 * - Accessing inherited variables
 * - Calling parent class methods using super (commented)
 */
public class childClassDemo extends parentclassdemo {
    // Method overriding: same method name and same parameters in parent and child class
    // but at runtime child class method will be executed
    // I have just enhanced the gear method in child class by adding new code and also calling parent class method

    // New method specific to child class
    public void engine() {
        System.out.println("new engine");
    }

    // Method to access inherited variable
    public void color() {
        System.out.println(color); // Accessing inherited variable
    }

    // Overridden method
    public void gear() {
        // function overriding - same method name and same parameters in parent and child class
        // but at runtime child class method will be executed
        // I have just enhanced the gear method in child class by adding new code and also calling parent class method
        // super.gear(); // calling parent class method (commented out)
        System.out.println("new gear system implemented in child class");
    }

    public static void main(String[] args) {
        // Creating child class object
        childClassDemo c1 = new childClassDemo();

        // Calling methods
        c1.engine();  // Child-specific method
        c1.gear();    // Overridden method
        c1.breaks();  // Inherited method
        c1.light();   // Inherited method
        c1.color();   // Child method accessing inherited variable
    }
}
