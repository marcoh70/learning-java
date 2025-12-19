package org.java.arrays;

import java.util.Arrays;
import java.util.List;

public class ListToArray {

    public static void main(String[] args) {

        List<String> strings = Arrays.asList("Apple", "Banana", "Cherry");

        String[] arr = strings.stream().toArray(String[]::new);
    }
}
