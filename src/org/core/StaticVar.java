package org.core;

public class StaticVar {

    String name;
    String address;
    static String city;
    static int i;
    //static block is used to initialize the static variable, it is executed only once when the class is loaded in the memory
    static {
    System.out.println("I am from static block");
    city="Banaglore";
    i=10;
    }
    //static variable is shared by all the objects of the class,
    // it is used to store common data for all the objects of the class
    //all static veriables are called class variable, it is used to store common data for all the objects of the class

    StaticVar(String name, String address)
    {
        this.name=name;
        this.address=address;

        i++;
        System.out.println("Value of i in constructor: "+i);
    }

    public void getAddress()
    {
        System.out.println(address + " " + city);
    }

    public static void getCity()
    {
        //static method can access only static variable and static method
        //static method cannot access non static variable and non static method
        //static method cannot use this keyword
        //static method can be called by class name and object name
        //static keyword is independent of object, it is used to call the static method without creating the object of the class
        //this methods are called class method, it is used to call the static method without creating the object of the class

        System.out.println(city);
    }



    public static void main(String[] args) {
        StaticVar sv = new StaticVar("Ekanth","bommanahali");
        StaticVar sv2 = new StaticVar("sam","E-city");
        StaticVar sv3 = new StaticVar("kam","banashankari");

        sv.getAddress();
        sv2.getAddress();
        sv3.getAddress();
            StaticVar.getCity();
            StaticVar.getCity();
            StaticVar.getCity();
            StaticVar.getCity();
    }




}
