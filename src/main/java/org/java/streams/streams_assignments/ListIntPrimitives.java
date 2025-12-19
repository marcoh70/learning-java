package org.java.streams.streams_assignments;

import java.util.OptionalDouble;
import java.util.stream.IntStream;

public class ListIntPrimitives {

    /*
        Stream a list of int primitives between the range of 0 (inclusive) and 5 (exclusive).  Calculate and
        output the average.
     */
    public static void main(String[] args) {
        OptionalDouble optionalDouble = IntStream.range(0,5)
                .average();
        optionalDouble.ifPresent(System.out::println);

        System.out.println(IntStream.range(0,5).sum());
    }


}
