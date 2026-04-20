package core;

/**
 * This class demonstrates another example of Nested Loops.
 *
 * This example shows:
 * - Nested loops for generating patterns
 * - Decreasing inner loop iterations
 * - Printing numbers in a triangular pattern
 */
public class NestedLoop2 {
    public static void main(String[] args) {
        int k = 1; // Counter for numbers to print

        // Outer loop: controls rows
        for (int i = 0; i <= 4; i++) {
            // Inner loop: prints numbers, iterations decrease with each row
            for (int j = 1; j <= 4 - i; j++) {
                System.out.print(k + " ");
                k++; // Increment counter
            }
            System.out.println(); // New line after each row
        }
        // Output: A triangular pattern of increasing numbers
    }
}
