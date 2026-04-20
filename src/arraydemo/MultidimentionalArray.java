package arraydemo;

/**
 * This class demonstrates multidimensional arrays (2D arrays) in Java.
 *
 * Multidimensional Arrays:
 * - Arrays of arrays, commonly 2D arrays for matrices/tables.
 * - Declared as type[][] arrayName = new type[rows][columns];
 * - Elements accessed using arrayName[row][column] indexing.
 *
 * This example shows:
 * - Creating and initializing 2D arrays
 * - Nested loops for traversing 2D arrays
 * - Finding minimum and maximum values in specific columns
 * - Basic matrix operations
 */
public class MultidimentionalArray {
    public static void main(String[] args) {
        // 2D array declaration and initialization
        // int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}; // Alternative initialization

        // Creating a 2x3 2D array
        int[][] arr = new int[2][3];
        arr[0][0] = 1;
        arr[0][1] = 2;
        arr[0][2] = 3;
        arr[1][0] = 4;
        arr[1][1] = 5;
        arr[1][2] = 6;

        // Printing specific element: second row, first column
        System.out.println("print second row first column" + arr[1][0]);

        // Nested loops to print the entire 2D array
        // Outer loop for rows
        for (int i = 0; i < arr.length; i++) {
            // Inner loop for columns
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println(); // New line after each row
        }

        // Another 2D array for finding min and max operations
        int[][] arr2 = {{2, 4, 5}, {3, 0, 7}, {1, 2, 9}};
        System.out.println("print minimum number from the above array");

        // Finding minimum value in the array
        int min = arr2[0][0];
        for (int i = 0; i < 3; i++) { // rows
            for (int j = 0; j < 3; j++) { // columns
                if (arr2[i][j] < min) {
                    System.out.println(min = arr2[i][j]);
                }
            }
        }

        // Finding min in column of the minimum value
        int[][] arr3 = {{2, 4, 5}, {3, 0, 7}, {1, 10, 9}};
        // Output should be min number which is 0 and find max number in the same column
        System.out.println("output should be min number which is 0 and find max number in the same column ");
        // Step 1: find minimum number from the above array
        // Step 2: find the column index of the minimum number
        // Step 3: find the maximum number from the same column

        int min1 = arr3[0][0];
        int minColIndex = 0;
        for (int i = 0; i < 3; i++) { // rows
            for (int j = 0; j < 3; j++) { // columns
                if (arr3[i][j] < min1) {
                    min1 = arr3[i][j];
                    minColIndex = j;
                }
            }
        }

        // Finding max in the same column as min
        int max = arr3[0][minColIndex];
        int k = 0;
        while (k < 3) {
            if (arr3[k][minColIndex] > max) {
                max = arr3[k][minColIndex];
            }
            k++;
        }
        System.out.println(max);

        // Alternative way using for loop (commented out)
        // for (int i = 0; i < 3; i++) {
        //     if (arr3[i][minColIndex] > max) {
        //         max = arr3[i][minColIndex];
        //     }
        // }
        // System.out.println("minimum number is " + min1);
        // System.out.println("maximum number from the same column is " + max);
    }
}
