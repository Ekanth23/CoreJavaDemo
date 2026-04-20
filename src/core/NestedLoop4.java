package core;

/**
 * This class demonstrates a complex pattern using Nested Loops.
 *
 * This example shows:
 * - Multiplication in inner loop
 * - Generating a pattern with multiplied values
 */
public class NestedLoop4 {
    public static void main(String[] args) {
        int k = 1; // Counter

        // Outer loop: controls rows
        for (int i = 1; i <= 5; i++) {
            // Inner loop: prints multiplied values
            for (int j = 1; j < i; j++) {
                System.out.print(k * 3 + "  ");
                k++; // Increment counter
            }
            System.out.println(); // New line after each row
        }
        // Output: Pattern of numbers multiplied by 3
    }
}
