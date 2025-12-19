package org.java.arrays;

public class ArrayIsUnique {

    public static void main(String[] args) {
        System.out.println(new ArrayIsUnique().isUnique(new int[]{11, 12, 13, 14, 15}));
    }

    public boolean isUnique(int[] nums) {

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i-1]+1) {
                return false;
            }
        }
        return true;
    }
}
