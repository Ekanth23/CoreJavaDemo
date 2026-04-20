package abstractiondemo;

/**
 * This abstract class demonstrates the concept of Abstraction in Object-Oriented Programming.
 *
 * OOP Concept: Abstraction
 * - Abstract classes cannot be instantiated directly.
 * - They can contain both abstract methods (without implementation) and concrete methods (with implementation).
 * - Abstract methods must be implemented by any concrete subclass.
 * - This class represents a generic aircraft with common features and an abstract method for body color.
 */
public abstract class ParentAirCraft {

    /**
     * Concrete method: Provides implementation for engine guidelines.
     * This method is inherited by subclasses and can be used as-is or overridden.
     */
    public void engine() {
        System.out.println("Follow Engine Rule");
    }

    /**
     * Concrete method: Provides implementation for safety guidelines.
     * This method is inherited by subclasses.
     */
    public void safetyguideline() {
        System.out.println("Follow Safety Guide");
    }

    /**
     * Abstract method: Declares the method signature but no implementation.
     * Subclasses must provide their own implementation of this method.
     * This represents the abstraction where the specific body color is defined by each aircraft type.
     */
    public abstract void bodyColor();
}
