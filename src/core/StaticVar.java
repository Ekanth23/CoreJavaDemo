package core;

/**
 * This class demonstrates Static Variables and Methods in Java.
 *
 * Static Members:
 * - Belong to the class rather than instances.
 * - Shared among all instances of the class.
 * - Can be accessed without creating an object.
 * - Memory allocated once when class is loaded.
 *
 * Static Variables:
 * - Declared with 'static' keyword.
 * - Common data shared by all objects.
 * - Accessed using class name or object reference.
 *
 * Static Methods:
 * - Can access only static variables and methods.
 * - Cannot use 'this' or 'super' keywords.
 * - Can be called without object instantiation.
 * - Cannot be overridden (but can be hidden).
 *
 * Static Block:
 * - Used to initialize static variables.
 * - Executed once when class is loaded.
 * - Runs before main method.
 *
 * This example shows:
 * - Static variables and their initialization
 * - Static block execution
 * - Static methods
 * - Instance vs static member access
 */
public class StaticVar {
    // Instance variables
    String name;
    String address;

    // Static variables: shared by all instances
    static String city;
    static int i;

    // Static block: initializes static variables
    static {
        System.out.println("I am from static block");
        city = "Bangalore";
        i = 10;
    }

    // static variable is shared by all the objects of the class,
    // it is used to store common data for all the objects of the class
    // all static variables are called class variable, it is used to store common data for all the objects of the class

    // Constructor
    StaticVar(String name, String address) {
        this.name = name;
        this.address = address;
        i++; // Modifying static variable
        System.out.println("Value of i in constructor: " + i);
    }

    // Instance method
    public void getAddress() {
        System.out.println(address + " " + city); // Accessing static variable
    }

    // Static method
    public static void getCity() {
        // static method can access only static variable and static method
        // static method cannot access non static variable and non static method
        // static method cannot use this keyword
        // static method can be called by class name and object name
        // static keyword is independent of object, it is used to call the static method without creating the object of the class
        // these methods are called class method, it is used to call the static method without creating the object of the class
        System.out.println(city);
    }

    public static void main(String[] args) {
        // Creating multiple objects
        StaticVar sv = new StaticVar("Ekanth", "bommanahali");
        StaticVar sv2 = new StaticVar("sam", "E-city");
        StaticVar sv3 = new StaticVar("kam", "banashankari");

        // Calling instance methods
        sv.getAddress();
        sv2.getAddress();
        sv3.getAddress();

        // Calling static method using class name
        StaticVar.getCity();
        StaticVar.getCity();
        StaticVar.getCity();
    }
}
