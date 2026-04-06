package org.core;

public class SuperChild extends SuperParent {
    String name = "Ekanth lingam";
    //super keyword is used to call variable, method and constructor of parent class
    public SuperChild()
    {
        //super keword should be the first statement in the constructor
        super();
        System.out.println("I am from child class constructor");
    }

    public void getStringData()
    {
            System.out.println(name);
            System.out.println("Super class variable value is:");
            System.out.println(super.name);
    }
    public void getData()
    {
        //super keyword is used to call the parent class method
        super.getData();
        System.out.println("I am from child class");
    }

    public static void main(String[] args) {
        SuperChild sc = new SuperChild();
        sc.getStringData();
        sc.getData();
    }
}
