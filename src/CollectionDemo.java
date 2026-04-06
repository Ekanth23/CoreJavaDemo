public class CollectionDemo {
    public static void main(String[] args) {

        int a[] = {4, 5, 5, 5, 5, 4, 6, 6, 9, 4, 8, 2};
        //print the unique values in the array
        //4 - repeated 3 times
        //5 - repeated 4 times
        //6 - repeated 2 times
        //9 - repeated 1 time
        //print the unique values in the array using hashmap

        java.util.HashMap<Integer, Integer> hm = new java.util.HashMap<>();
        for (int i = 0; i < a.length; i++) {
            if (hm.containsKey(a[i])) {
                hm.put(a[i], hm.get(a[i]) + 1);

            } else {
                hm.put(a[i], 1);
            }

        }
        hm.entrySet().forEach(e -> {
            System.out.println(e.getKey() + " - repeated " + e.getValue() + " times");
            if(e.getValue()==1)
            {
                System.out.println(e.getKey()+" is a unique value in the array");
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
