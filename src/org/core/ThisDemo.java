package org.core;

public class ThisDemo {
    int a = 10;
    public void getData()
    {
        //this keyword is used to call the current class variable, method and constructor
        //this keyword is used to differentiate the local variable and instance variable
        //this keyword should be the first statement in the constructor
        //this keyword is used to call the current class method

        int a=30;
        int b=a+this.a;
        System.out.println("print the local and global variable together"+b);
        System.out.println(a);
        System.out.println(this.a);
        System.out.println("I am from getData method");

    }

    public static void main(String[] args) {
        ThisDemo td = new ThisDemo();
        td.getData();
    }
}
