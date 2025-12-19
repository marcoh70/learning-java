package org.java.arrays;

/**
 * Exercise: Print and calculate the diagonal elements of a matrix

 */
public class DiagonalElements {

    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},{4,5,6,6},{7,8,9},{10,11,12}};
        System.out.println(matrix.length);
        System.out.println(matrix[0].length);
        traverseArray(matrix);
    }

    public static int traverseArray(int[][] matrix) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {

                if (i == j) {
                    sum = sum + matrix[i][j];
                } else {
                    System.out.println(matrix[i][j]);
                }
            }
        }
        return sum;
    }
}
