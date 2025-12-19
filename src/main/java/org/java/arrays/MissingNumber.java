package org.java.arrays;

/*
    Write Java function called findMissingNumberInArray that takes an integer array containing n-1
    unique elements from a range of 1 to n, with one missing number, and returns the missing number.
Example
    myArray = {1,2,3,4,6}
    findMissingNumberInArray(myArray, 6) // 5
 */
public class MissingNumber {

    public static void main(String[] args) {
        int[] myArray = {1,2,3,4,6};
        findMissingNumberInArray(myArray);
    }

    public static void findMissingNumberInArray(int[] myArray) {
        for (int i = 0; i < myArray.length; i++) {
         if (myArray[i] != (i + 1)) {
             System.out.println(i + 1);
         }
        }
    }
}
