package core;

/**
 * This interface demonstrates the concept of Interfaces in Java.
 *
 * Interfaces:
 * - Abstract type that defines a contract for classes to implement.
 * - Can contain abstract methods (without implementation) and constants.
 * - All methods are public and abstract by default (until Java 8).
 * - Variables are public, static, and final by default.
 * - Classes implement interfaces using the 'implements' keyword.
 * - A class can implement multiple interfaces (multiple inheritance).
 *
 * OOP Concept: Abstraction
 * - Interfaces provide 100% abstraction.
 * - They define what a class should do, not how to do it.
 *
 * This interface represents continental traffic rules.
 */
public interface ContinentalTraffic {
    // Interface method (public and abstract by default)
    public void trainingSymbols();
}
