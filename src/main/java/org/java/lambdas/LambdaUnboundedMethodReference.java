package org.java.lambdas;

import java.util.Collections;
import java.util.function.BiFunction;
import java.util.function.Function;

public class LambdaUnboundedMethodReference {

    public static void main(String[] args) {

        Function<String, String> function = s -> s.toUpperCase();
        Function<String, String> function1 = String::toUpperCase;

        BiFunction<String, String, Integer> biFunction = (s1, s2) -> s1.compareTo(s2);
        BiFunction<String, String, String> biFunction1 = String::concat;

        BiFunction<String, String, String> biFunction2 = String::concat;


        System.out.println(biFunction2.apply("String uno", "String dos"));
        System.out.println(biFunction.apply("One", "Two"));
    }
}
