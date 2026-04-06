package arraydemo;

public class BasicofArray {
    public static void main(String[] args) {
        //a container which can hold multiple values of same data type is called array
        //array is a collection of similar data type
        //array is a data structure which can hold fixed number of values of same data type
        //new keyword is used to create array by allocating memory to it

        int a[] = new int[5];//declaration and instantiation of array
        //int a[]=new int[]{10,20,30,40,50};//declaration, instantiation and initialization of array
        //a[] holds the reference of array and new keyword is used to create array by allocating memory to it
        a[0] = 10;//initialization of array
        a[1] = 20;
        a[2] = 30;
        a[3] = 40;
        a[4] = 50;
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

//        System.out.println(a[0]);
//        System.out.println(a[1]);
//        System.out.println(a[2]);
//        System.out.println(a[3]);
//        System.out.println(a[4]);

        //array literal
        int b[] = {60, 70, 80, 90, 100};//declaration, instantiation and initialization of array
        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]);
        }
    }
}
