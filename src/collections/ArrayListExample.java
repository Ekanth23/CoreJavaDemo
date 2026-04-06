package collections;

import java.util.ArrayList;

public class ArrayListExample {
    //ArrayList, LinkedList, vector classes implements the List interface,
    // it is a resizable array, it is part of the java.util package
    //ArrayList is a resizable array, it is part of the java.util package,
    // it is a class that implements the List interface
    //ArrayList allows duplicate values, it maintains the insertion order,
    // it is not synchronized, it allows random access
    //ArrayList can be used to store any type of data, it can be used to store objects of any class
    //ArrayList is a dynamic array, it can grow and shrink in size dynamically
    //ArrayList is implemented as a resizable array, it uses an array to store the elements,
    // when the array is full, it creates a new array with double the size and copies the old elements to the new array

    public static void main(String[] args) {

        ArrayList<String> a = new ArrayList<>();
        a.add("Ekanth");
        a.add("Sam");
        a.add("kam");
        a.add("java");
        System.out.println(a);
        a.add(2,"lingam");
        System.out.println(a);
        a.remove(3);
        System.out.println(a);
        a.set(1,"samantha");
        //set method is used to replace the element at the specified index with the specified element
        System.out.println(a);
        //get method is used to return the element at the specified index
        System.out.println("get method"+a.get(2));
        System.out.println(a.contains("contains method: "+"java"));
        //contains method is used to check whether the specified element is present in the list or not
        System.out.println("size method"+a.size());
        //indexOf method is used to return the index of the first occurrence of the specified element in the list, it returns -1 if the element is not found
        System.out.println(a.indexOf("indexOf method"+"lingam"));
        //isEmpty method is used to check whether the list is empty or not, it returns true if the list is empty, otherwise it returns false
        System.out.println("is empty method"+a.isEmpty());



                    }
}
