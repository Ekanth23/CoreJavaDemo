package core;

import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * This class demonstrates the usage of Calendar class in Java.
 *
 * Calendar Class:
 * - Abstract class for converting between a Date object and a set of calendar fields.
 * - Provides methods to manipulate calendar fields like YEAR, MONTH, DAY, etc.
 * - Used for date and time operations.
 * - getInstance() method returns a Calendar instance based on current time and locale.
 * - Part of java.util package.
 *
 * This example shows:
 * - Getting current date and time
 * - Formatting dates using SimpleDateFormat
 * - Accessing specific calendar fields like DAY_OF_MONTH and MINUTE
 */
public class CalendarDemo {
    public static void main(String[] args) {
        // Getting a Calendar instance representing current date and time
        Calendar c = Calendar.getInstance();

        // Printing the current date and time
        System.out.println(c.getTime());

        // Formatting the date using SimpleDateFormat
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        System.out.println(sdf.format(c.getTime()));

        // Accessing specific calendar fields
        System.out.println(c.get(Calendar.DAY_OF_MONTH)); // Day of the month
        System.out.println(c.get(Calendar.MINUTE)); // Current minute
    }
}
