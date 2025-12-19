package org.java.lambdas;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

public class LambdaStaticMethodReference {

    public static void main(String[] args) {

        Consumer<List<Integer>> listConsumer = list -> Collections.sort(list);
        Consumer<List<Integer>> listConsumer1 = Collections::sort;

        List<Integer> integers = Arrays.asList(5,7,3,5,1);
        List<Integer> integers1 = Arrays.asList(8,5,9,2,5,1);

        listConsumer.accept(integers);
        System.out.println(integers);

        listConsumer1.accept(integers1);
        System.out.println(integers1);
    }
}
