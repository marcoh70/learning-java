package org.java.lambdas;

import java.time.LocalTime;
import java.util.function.Supplier;

/*
    Supplier is a functional interface i.e. one abstract method
    T get();
 */
public class LambdaSupplier {

    public static void main(String[] args) {
        LambdaSupplier lambdaSupplier = new LambdaSupplier();
        lambdaSupplier.supplier();
    }


    public void supplier() {
        Supplier<Integer> integerSupplier = () -> new Integer(77);
        System.out.println(integerSupplier.get());

        Supplier<StringBuilder> builderSupplier = () -> new StringBuilder();
        System.out.println(builderSupplier.get().append("some text"));

        Supplier<LocalTime> localTimeSupplier = () -> LocalTime.now();
        System.out.println(localTimeSupplier.get());

        Supplier<Double> sRandom = () -> Math.random();
        System.out.println(sRandom.get());


    }
}
