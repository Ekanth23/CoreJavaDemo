package core;

/**
 * This class demonstrates another pattern using Nested Loops.
 *
 * This example shows:
 * - Increasing inner loop iterations
 * - Printing numbers in a right-angled triangular pattern
 */
public class NestedLoop3 {
    public static void main(String[] args) {
        int k = 1; // Counter for numbers

        // Outer loop: controls rows
        for (int i = 0; i <= 4; i++) {
            // Inner loop: iterations increase with each row
            for (int j = 1; j <= i; j++) {
                System.out.print(k + " ");
                k++; // Increment counter
            }
            System.out.println(); // New line after each row
        }
        // Output: Right-angled triangle of increasing numbers
    }
}
