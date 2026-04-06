package org.core;

public class constructorDemo {
    //constructor is a special method which is used to initialize the object of the class
    //constructor name should be same as class name
    //constructor does not have return type
    //constructor is called when we create an object of the class
    //constructor can be overloaded
    //constructor can be default or parameterized

    //default constructor = implicit constructor
    public constructorDemo() {
        System.out.println("This is default constructor");
    }
    //parameterized constructor = explicit constructor
    public constructorDemo(int a, int b) {
        System.out.println("This is parameterized constructor");

    }

    constructorDemo(String name) {
        System.out.println("This is parameterized constructor with string argument: "+name);
    }
    public void getData() {
        System.out.println("I am the method");
    }

    public static void main(String[] args) {
        constructorDemo cd = new constructorDemo();
        constructorDemo cd1 = new constructorDemo(2, 4);
        constructorDemo cd2 = new constructorDemo("John");
    }
}
