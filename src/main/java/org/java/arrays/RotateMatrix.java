package org.java.arrays;

/*
    Given an image represented by an NxN matrix write a method to rotate the image by 90 degrees.
    You have to rotate the image in-place, which means you have to modify the input 2D matrix directly.
    DO NOT allocate another 2D matrix and do the rotation.
 */
public class RotateMatrix {

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3, 4, 5},
                          {6, 7, 8, 9, 10},
                          {11,12,13,14,15},
                          {16,17,18,19,20},
                          {21,22,23,24,25}}; // 3x3 matrix
        rotateMatrix4(matrix);
        printMatrix(matrix);
    }

    public static void rotateMatrix(int[][] matrix) {
        int n = matrix.length; // number of rows
        for (int i = 0; i < n / 2; i++) {
            for (int j = i; j < n - i - 1; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - 1 - j][i];
                matrix[n - 1 - j][i] = matrix[n - 1 - i][n - 1 - j];
                matrix[n - 1 - i][n - 1 - j] = matrix[j][n - 1 - i];
                matrix[j][n - 1 - i] = temp;
            }
        }
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[][] rotateMatrix2(int[][] matrix) {
        int row = 0;
        int col = 0;
        int temp = 0;
        int[][] tempMatrix = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix.length ; j++) {
                row = matrix.length - 1 - j;
                col = i;
                System.out.println(matrix[row][col]);
                tempMatrix[i][j] = matrix[row][col];
                System.out.println(matrix[i][j]);
                temp++;
            }
        }
        return tempMatrix;
    }

    public static boolean rotateMatrix3(int[][] matrix) {
        if (matrix.length == 0 || matrix.length != matrix[0].length) {
            return false;
        }
        int n = matrix.length; // number of rows
        for (int layer = 0; layer < n / 2; layer++) {
            int first = layer;
            int last = n - 1 - layer;
            for (int i = first; i < last; i++) {
                int offset = i - first;
                int top = matrix[first][i]; // save top
                // left -> top
                matrix[first][i] = matrix[last - offset][first];
                // bottom -> left
                matrix[last - offset][first] = matrix[last][last - offset];
                // right -> bottom
                matrix[last][last - offset] = matrix[i][last];
                // top -> right
                matrix[i][last] = top;

            }
        }
        return true;
    }

    /*
        {0,0} -> top       top = {i,j+i} 1, 2, 3, 4, 6
        {2,0} -> {0,0}     {i,j+i} = {last - j - i, i} 13, 9, 5, 1, 10
        {2,2} -> {2,0}     {last - j - i, i} = {last - i, last-j - i} 16, 15, 14, 13, 11
        {0,2} -> {2,2}     {last - i, last-j-i} = {j+i, last - i} 4, 8, 12, 16, 7
        top -> {0,2}       {j+i, last - i} = {top} 1, 2, 3, 4, 16, 6
     */

    public static void rotateMatrix4(int[][] matrix) {
        int last = matrix.length - 1;
        for (int i = 0; i < matrix.length / 2; i++) {
            for (int j = i; j < matrix.length - i - 1; j++) {
                int temp = matrix[i][j]; // 6
                matrix[i][j] = matrix[last - j][i]; // 10
                matrix[last - j][i] = matrix[last - i][last - j]; // 11,
                matrix[last - i][last - j] = matrix[j][last-i]; // 7
                matrix[j][last - i] = temp; // 6
            }
        }

    }


}
