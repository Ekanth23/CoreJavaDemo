package core;

/**
 * This class demonstrates Exception Handling in Java.
 *
 * Exception Handling:
 * - Mechanism to handle runtime errors and prevent program crashes.
 * - Uses try-catch-finally blocks.
 * - try: Code that might throw an exception.
 * - catch: Handles the exception thrown by try block.
 * - finally: Code that executes regardless of exception occurrence.
 * - Multiple catch blocks can be used for different exception types.
 * - Exception hierarchy: Throwable -> Exception -> RuntimeException, etc.
 *
 * Types of Exceptions:
 * - Checked: Checked at compile time (e.g., IOException).
 * - Unchecked: Not checked at compile time (e.g., ArithmeticException, NullPointerException).
 *
 * This example shows:
 * - Handling ArithmeticException (division by zero)
 * - Multiple catch blocks
 * - finally block execution
 */
public class ExceptionDemo {
    // where finally block is not executed?
    // it will not execute when we forcefully stop the jvm
    // try catch mechanism
    // try block is used to write the code which may throw an exception
    // catch block is used to handle the exception thrown by the try block
    // finally block is used to write the code which will be executed whether an exception is thrown or not
    // throw keyword is used to throw an exception explicitly
    // throws keyword is used to declare the exception thrown by the method, it is used to propagate the exception to the caller method
    // checked exception is the exception which is checked at compile time, it is the subclass of Exception class except RuntimeException class
    // unchecked exception is the exception which is not checked at compile time, it is the subclass of RuntimeException class
    // exception handling is used to handle the runtime errors, it is used to prevent the program from crashing and to provide a user friendly message to the user
    // exception handling is used to handle the exceptions thrown by the program, it is used to prevent the program from crashing and to provide a user friendly message to the user
    // exception handling is used to handle the exceptions thrown by the program, it is used to prevent the program from crashing and to provide a user friendly message to the user

    // one try can be followed by multiple catch blocks,
    // but only one catch block will be executed for a particular exception

    public static void main(String[] args) {
        int b = 7;
        int c = 0;
        // ExceptionDemo ed = new ExceptionDemo();

        try {
            // Code that might throw an exception
            int k = b / c; // This will throw ArithmeticException
            System.out.println("Result: " + k);
        } catch (ArithmeticException at) {
            // Handling ArithmeticException
            System.out.println("Cannot divide by zero");
        } catch (NullPointerException nul) {
            // Handling NullPointerException
            System.out.println("Null pointer exception");
        } catch (ArrayIndexOutOfBoundsException e) {
            // Handling ArrayIndexOutOfBoundsException
            System.out.println("Array index out of bounds exception");
        } catch (Exception e) {
            // Generic exception handler (catch-all)
            System.out.println("General exception occurred");
        } finally {
            // This block always executes
            System.out.println("This block will always be executed");
        }
    }
}
