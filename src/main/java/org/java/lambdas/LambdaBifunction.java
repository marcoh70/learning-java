package org.java.lambdas;

import java.util.function.BiFunction;

/*
    BiFunction<T, U, R> is a functional interface i.e. one abstract method.
    Method: R apply<T, U>
    Used for transform the input into an output (types different)

    2 first parameters are the input type
    3rd parameter is the output type
 */
public class LambdaBifunction {

    public static void main(String[] args) {

        BiFunction<String, String, Integer> biFunction = (t,u) -> t.length() + u.length();
        System.out.println("Bifunction length "+ biFunction.apply("This is an", "Example"));

        BiFunction<String, String, String> biFunctionString = (t,u) -> t.concat(u);
        System.out.println("Binfunction string "+ biFunctionString.apply("Hello ", "World ").concat("Example"));
    }
}
