package org.java.lambdas;

import java.util.function.BinaryOperator;

public class LambdaBinaryOperator {

    public static void main(String[] args) {
        BinaryOperator<String> binaryOperator = (s1, s2) -> s1.concat(s2);
        System.out.println(binaryOperator.apply("My name is: ", "Marko"));

    }
}
