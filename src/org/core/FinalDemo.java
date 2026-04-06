package org.core;

public class FinalDemo {
    //final keyword is uesed to restrict the actions
    //final keyword is used to declare a constant variable, it is used to prevent the variable from being modified
    //final variable should be initialized at the time of declaration or in the constructor, it cannot be left uninitialized
    final int a=11;
    final String name="Ekanth";
    final static String cityname="Bangalore";

    public static void main(String[] args) {
        FinalDemo fd = new FinalDemo();
        System.out.println(fd.a);
        System.out.println(fd.name);
        System.out.println(FinalDemo.cityname);
    }
}
