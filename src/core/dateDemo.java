package core;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * This class demonstrates the usage of Date class and SimpleDateFormat in Java.
 *
 * Date Class:
 * - Represents a specific instant in time, with millisecond precision.
 * - Part of java.util package.
 * - Constructor Date() creates a Date object representing current date and time.
 * - toString() method returns a string representation of the date.
 *
 * SimpleDateFormat:
 * - Class for formatting and parsing dates in a locale-sensitive manner.
 * - Allows custom date and time formatting using patterns.
 * - Part of java.text package.
 * - format() method formats a Date into a string.
 *
 * This example shows:
 * - Creating Date objects
 * - Formatting dates with different patterns
 * - Displaying current date and time
 */
public class dateDemo {

    public static void main(String[] args)
    {
        // Creating a Date object representing current date and time
        Date d=new Date();

        // Creating SimpleDateFormat objects with different patterns
        SimpleDateFormat sd=new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        SimpleDateFormat sdf=new SimpleDateFormat("MM/dd/yyyy");
//        System.out.println(d.toString()); // Default string representation
        System.out.println(sdf.format(d)); // Date only
        System.out.println(sd.format(d)); // Date and time
    }
}
