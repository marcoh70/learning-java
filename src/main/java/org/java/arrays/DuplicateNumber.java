package org.java.arrays;

import java.util.Arrays;

/*
    Write a function which takes integer array as a parameter and returns a new integer array with unique elements. (remove duplicates)
Example
    removeDuplicates({1, 1, 2, 2, 3, 4, 5})
    Output : [1, 2, 3, 4, 5]
 */
public class DuplicateNumber {

    public static void main(String[] args) {
        int[] myArray = {1, 1, 2, 2, 3, 4, 5};
        int[] result = removeDuplicates(myArray);
        result = removeDuplicates2(myArray);
        System.out.println(Arrays.toString(result)); //;
    }

    public static int[] removeDuplicates(int[] myArray) {
        int length = myArray.length;
        int[] uniqueArray = new int[length];
        int cont = 0;
        while (cont < length) {
            uniqueArray[cont] = myArray[cont];
            for (int i = cont+1; i < length; i++) {
                if (uniqueArray[cont] == myArray[i]) {
                    cont++;
                    break;
                }
            }
            cont++;
        }
        return uniqueArray;
    }

    // SECOND SOLUTION
    public static int[] removeDuplicates2(int[] array) {
        int n = array.length;
        int[] uniqueArray = new int[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;
            for (int j = i + 1; j < n; j++) {
                if (array[i] == array[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                uniqueArray[index++] = array[i];
            }
        }

        return Arrays.copyOf(uniqueArray, index);
    }
}
