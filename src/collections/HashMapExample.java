package collections;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapExample {
    //HashMap is a class in java.util package, it is used to store the data in key-value pair, it is based on the hash code of the key, it is not synchronized, it allows null key and null value, it does not maintain the order of the elements, it provides constant time performance for basic operations like get and put, it is part of the Java
    //Collections Framework and is available in the java.util package.
    public static void main(String[] args) {
        java.util.HashMap<Integer, String> hm = new java.util.HashMap<>();
        hm.put(1, "Ekanth");
        hm.put(2, "Sam");
        hm.put(3, "kam");
        hm.put(4, "java");
        System.out.println(hm);
        hm.put(2, "samantha");
        System.out.println(hm);
        hm.remove(3);
        System.out.println(hm);
        System.out.println(hm.get(1));
        System.out.println(hm.containsKey(2));
        System.out.println(hm.containsValue("java"));
        System.out.println(hm.size());
        System.out.println(hm.isEmpty());
        System.out.println("iterating the elements in the hashmap using entryset");
        Set<Map.Entry<Integer, String>> set = hm.entrySet();
        for (Map.Entry<Integer, String> e : set) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}

