package interfaceDemo;

/**
 * This interface demonstrates Interface definition in Java.
 *
 * Interfaces:
 * - Abstract type that defines a contract for implementing classes.
 * - All methods are public and abstract by default (before Java 8).
 * - Variables are public, static, and final by default.
 * - Cannot be instantiated directly.
 * - Classes implement interfaces using 'implements' keyword.
 * - Support multiple inheritance through interfaces.
 *
 * OOP Concept: Abstraction
 * - Interfaces provide complete abstraction.
 * - Define what classes should do, not how they should do it.
 * - Enable loose coupling and polymorphism.
 *
 * This interface represents central traffic control signals.
 */
public interface CentralTrafic {
    int a = 4; // public static final by default

    // Abstract methods (public abstract by default)
    public void greenGo();
    public void redStop();
    public void yellowWait();
}
