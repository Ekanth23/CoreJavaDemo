package collection;

/**
 * This class demonstrates the use of HashMap to count the frequency of elements in an array
 * and identify unique elements (those appearing only once).
 *
 * Key concepts:
 * - Collections Framework: Using HashMap to store key-value pairs for counting occurrences.
 * - No specific OOP concepts like inheritance or polymorphism are demonstrated here; it's a procedural example.
 */
public class CollectionDemo {
    public static void main(String[] args) {

        // Sample array with repeated elements
        int a[] = {4, 5, 5, 5, 5, 4, 6, 6, 9, 4, 8, 2};

        // Goal: Print the frequency of each unique value and identify unique values (appearing once)

        // Using HashMap to count frequencies: key is the number, value is the count
        java.util.HashMap<Integer, Integer> hm = new java.util.HashMap<>();

        // Iterate through the array and update the count in the map
        for (int i = 0; i < a.length; i++) {
            if (hm.containsKey(a[i])) {
                // If key exists, increment the count
                hm.put(a[i], hm.get(a[i]) + 1);
            } else {
                // If key doesn't exist, add it with count 1
                hm.put(a[i], 1);
            }
        }

        // Iterate through the map entries to print frequencies and check for unique values
        hm.entrySet().forEach(e -> {
            System.out.println(e.getKey() + " - repeated " + e.getValue() + " times");
            if (e.getValue() == 1) {
                System.out.println(e.getKey() + " is a unique value in the array");
            }
        });

//        System.out.println("print the unique values in the array using ArrayList");
//        int a1[] = {4, 5, 5, 5, 5, 4, 6, 6, 9, 4};
//        int k=0;
        //print the unique values using ArrrayList
//        java.util.ArrayList<Integer> al = new java.util.ArrayList<>();
//        for (int i = 0; i < a1.length; i++) {
//            if (!al.contains(a1[i])) {
//                al.add(a1[i]);
//                k++;
//            }
//        }
//        System.out.println(al);
//        System.out.println("no of unique no: "+k);
    }
}
