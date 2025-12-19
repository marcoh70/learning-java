package org.java.lambdas;

import java.util.function.UnaryOperator;

/*
    UnaryOperator<T> extends Function<T,T> is functional interface i.e. one abstract method.
    Method: T apply(T t)
    Used for: Transform the input into an output (Types are the same)

    The input and the output are of the same type
    This is the different again Function<T,R> with method R apply(T t).
 */
public class LambdaUnaryOperator {

    public static void main(String[] args) {
        UnaryOperator<String> unaryOperator = (s) -> "My name is: ".concat(s);
        System.out.println(unaryOperator.apply("Marko"));
    }
}
