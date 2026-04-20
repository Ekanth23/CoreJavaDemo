package interfaceDemo;

import core.ContinentalTraffic;

/**
 * This class demonstrates Interface Implementation and Polymorphism in Java.
 *
 * OOP Concept: Abstraction and Polymorphism
 * - Interfaces provide 100% abstraction.
 * - Classes implement interfaces using 'implements' keyword.
 * - A class can implement multiple interfaces (multiple inheritance).
 * - Interface methods must be implemented by the implementing class.
 * - Runtime polymorphism through interface references.
 *
 * This example shows:
 * - Implementing multiple interfaces
 * - Method overriding for interface methods
 * - Upcasting: treating subclass objects as interface types
 * - Polymorphic method calls
 * - Specific methods in implementing class
 */
public class AustralianTrafic implements interfaceDemo.CentralTrafic, ContinentalTraffic {
    public static void main(String[] args) {
        // Upcasting: Interface reference pointing to implementing class object
        interfaceDemo.CentralTrafic ct = new AustralianTrafic();
        ct.greenGo();   // Interface method
        ct.redStop();   // Interface method
        ct.yellowWait(); // Interface method

        // Specific method: can only be called with class reference
        // walkonsymbol() method is specific to AustralianTrafic class,
        // so we need to create an object of AustralianTrafic class to call it
        AustralianTrafic at = new AustralianTrafic();
        at.walkonsymbol();

        // Another interface reference
        ContinentalTraffic ct1 = new AustralianTrafic();
        ct1.trainingSymbols(); // Interface method
    }

    // Implementing CentralTrafic interface methods
    @Override
    public void greenGo() {
        System.out.println("Green light implementation");
    }

    @Override
    public void redStop() {
        System.out.println("Red light implementation");
    }

    @Override
    public void yellowWait() {
        System.out.println("Yellow light implementation");
    }

    // Specific method for Australian traffic
    public void walkonsymbol() {
        System.out.println("Walk on symbol implementation");
    }

    // Implementing ContinentalTraffic interface method
    @Override
    public void trainingSymbols() {
        System.out.println("Training symbols implementation");
    }
}
