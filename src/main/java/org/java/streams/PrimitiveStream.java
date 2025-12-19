package org.java.streams;

import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class PrimitiveStream {

    public static void main(String[] args) {

        OptionalInt max = IntStream.of(10,20,30)
                            .max();
        max.ifPresent(System.out::println);

        OptionalInt min = IntStream.of(10,20,30)
                            .min();
        min.ifPresent(System.out::println);

        OptionalDouble avg = DoubleStream.of(10.23,23.6,56.23)
                            .average();
    }
}
