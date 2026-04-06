package collections;

import java.util.Map;
import java.util.Set;

public class HashTableExample {
    //HashTable is a class in java.util package, it is used to store the data in key-value pair, it is based on the hash code of the key, it is synchronized, it does not allow null key and null value, it does not maintain the order of the elements, it provides constant time performance for basic operations like get and put, it is part of the Java Collections Framework and is available in the java.util package.
    //thread safe, it is synchronized, it does not allow null key and null value, it does not maintain the order of the elements, it provides constant time performance for basic operations like get and put, it is part of the Java Collections Framework and is available in the java.util package.
    //iterator will not work in hashtable because it is synchronized, it will throw ConcurrentModificationException,
    // we can use Enumeration to traverse the elements in the hashtable, it is part of the java.util package, it is an interface that provides methods to traverse the elements in the collection, it has two methods hasMoreElements() and nextElement()
    public static void main(String[] args) {
        java.util.Hashtable<Integer, String> hm = new java.util.Hashtable<>();
        hm.put(1, "Ekanth");
        hm.put(2, "Sam");
        hm.put(3, "kam");
        hm.put(4, "");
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

