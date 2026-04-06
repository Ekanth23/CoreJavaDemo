package arraydemo;

public class MultidimentionalArray {
    public static void main(String[] args) {
//        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] arr=new int[2][3];
        arr[0][0]=1;
        arr[0][1]=2;
        arr[0][2]=3;
        arr[1][0]=4;
        arr[1][1]=5;
        arr[1][2]=6;
        //print second row first column
        System.out.println("print second row first column"+arr[1][0]);
        for (int i = 0; i < arr.length; i++) {//row

            for (int j = 0; j < arr[i].length; j++) {//column

                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        int[][] arr2 = {{2, 4, 5}, {3, 0, 7}, {1, 2, 9}};
        System.out.println("print minimum number from the above array");
        int min=arr2[0][0];
        for (int i = 0; i < 3; i++) {//row

            for (int j = 0; j < 3; j++) {//column
                if(arr2[i][j]<min)
                {
                  System.out.println(min=arr2[i][j]);
                }
            }
        }

        int[][] arr3 = {{2, 4, 5}, {3, 0, 7}, {1, 10, 9}};
        //output shuld be min number which is 0 and find max number in the same colum
        System.out.println("output shuld be min number which is 0 and find max number in the same colum ");
        //step 1: find minimum number from the above array
        //stpe 2: find the column index of the minimum number
        //step 3: find the maximum number from the same column
        int min1=arr3[0][0];
        int    minColIndex=0;
        for (int i = 0; i < 3; i++) {//row

            for (int j = 0; j < 3; j++) {//column
                if(arr3[i][j]<min1)
                {
                  min1=arr3[i][j];
                  minColIndex=j;
                }
            }
        }

        int max=arr3[0][minColIndex];
        int k=0;
         while(k<3)
         {
             if(arr3[k][minColIndex]>max)
             {
                 max=arr3[k][minColIndex];
             }
             k++;
         }
         System.out.println(max);
//        for (int i = 0; i < 3; i++) {//row
//
//                if(arr3[i][minColIndex]>max)
//                {
//                  max=arr3[i][minColIndex];
//                }
//            }
//        System.out.println("minimum number is "+min1);
//        System.out.println("maximum number from the same column is "+max);
    }
}
