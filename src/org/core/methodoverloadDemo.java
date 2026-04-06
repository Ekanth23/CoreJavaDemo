package org.core;

public class methodoverloadDemo {
    //Method overloading is a feature in Java that allows a class to have more than one method
    // with the same name, as long as their parameter lists are different.
    // This is also known as compile-time polymorphism.
    // The compiler determines which method to call based on the number and type of arguments
    // passed to the method.
    public void getData(int a )
    {
        System.out.println("Integer value is: "+a);
    }
    public void getData(String a)
    {
        System.out.println("String value is: "+a);
    }
    public void getData(int a, int b)
    {
        System.out.println("Sum of two integer values is: "+(a+b));
    }

    public static void main(String[] args) {
        methodoverloadDemo obj = new methodoverloadDemo();
        obj.getData(10);
        obj.getData("Hello");
        obj.getData(5, 15);
    }
}
