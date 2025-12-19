package org.java.arrays;

import java.util.Arrays;

/*
    Given an array, write a function to get first, second best scores from the array and return it in new array.
    Array may contain duplicates.
Example
    myArray = {84,85,86,87,85,90,85,83,23,45,84,1,2,0}
    firstSecond(myArray) // {90, 87}
 */
public class BestScore {

    public static void main(String[] args) {
        int [] myArray = {84,85,86,87,85,90,85,83,23,45,84,1,2,0,88};
        System.out.println(Arrays.toString(firstSecond(myArray)));

    }

    public static int[] firstSecond(int[] myArray) {
        int[] maxScore = new int[2];
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] > maxScore[0]) {
                maxScore[1] = maxScore[0];
                maxScore[0] = myArray[i];
            } else if (myArray[i] > maxScore[1]) {
                maxScore[1] = myArray[i];
            }
        }
        return maxScore;
    }
}
