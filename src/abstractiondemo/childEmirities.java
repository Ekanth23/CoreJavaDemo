package abstractiondemo;

/**
 * This class demonstrates Abstraction in OOP.
 *
 * OOP Concept: Abstraction
 * - Abstraction is the process of hiding implementation details and showing only the functionality to the user.
 * - It is achieved using abstract classes and interfaces.
 * - Abstract classes can have abstract methods (without body) that must be implemented by subclasses.
 * - Here, childEmirities extends the abstract class ParentAirCraft and provides implementation for the abstract method bodyColor().
 */
public class childEmirities extends ParentAirCraft {
    public static void main(String[] args) {
        // Creating an object of childEmirities (subclass)
        childEmirities p1 = new childEmirities();

        // Calling inherited methods from ParentAirCraft
        p1.engine();        // Concrete method implemented in parent
        p1.safetyguideline(); // Concrete method implemented in parent
        p1.bodyColor();     // Abstract method implemented in this subclass
    }

    /**
     * Implementation of the abstract method bodyColor() from ParentAirCraft.
     * This method provides the specific body color for this aircraft type.
     */
    public void bodyColor() {
        System.out.println("Red Color on the Body");
    }
}
