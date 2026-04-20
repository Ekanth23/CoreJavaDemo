package core;

/**
 * This class demonstrates Nested Loops in Java.
 *
 * Nested Loops:
 * - Loops inside other loops.
 * - Outer loop controls the number of iterations of inner loop.
 * - Commonly used for working with multidimensional data structures.
 * - Execution: For each iteration of outer loop, inner loop runs completely.
 *
 * This example shows:
 * - Nested for loops
 * - Printing iteration counts for both outer and inner loops
 * - Understanding loop execution flow
 */
public class NestedLoop {
    public static void main(String[] args) {
        // Nested for loops: outer loop runs 4 times, inner loop runs 4 times for each outer iteration
        for (int i = 1; i <= 4; i++) {
            System.out.println("Outer loop iteration: " + i);
            for (int j = 1; j <= 4; j++) {
                System.out.println("  Inner loop iteration: " + j);
            }
        }
        // Total iterations: 4 (outer) * 4 (inner) = 16
    }
}
