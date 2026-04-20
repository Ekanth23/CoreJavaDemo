package core;

/**
 * This class demonstrates While and Do-While loops in Java.
 *
 * While Loop:
 * - Entry-controlled loop.
 * - Condition is checked before executing the loop body.
 * - May not execute at all if condition is false initially.
 * - Syntax: while(condition) { statements; }
 *
 * Do-While Loop:
 * - Exit-controlled loop.
 * - Loop body executes at least once before checking condition.
 * - Condition is checked after executing the loop body.
 * - Syntax: do { statements; } while(condition);
 *
 * This example shows:
 * - Commented out while loop example
 * - Do-while loop that executes once despite false condition
 */
public class WhileLoop {
    public static void main(String[] args) {
        // Example of while loop (commented out)
        // int count = 0;
        // while (count <= 5) {
        //     System.out.println("Count: " + count);
        //     count++;
        // }

        // Do-while loop: executes at least once
        int j = 20;
        do {
            j++; // Increment j
            System.out.println("Value of j: " + j);
        } while (j > 30); // Condition is false, but loop runs once
    }
}
