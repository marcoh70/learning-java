package org.java.streams;

import java.util.stream.Stream;

/*
    Infinite stream of random unordered numbers between 0..9 inclusive
    Method: Stream<T> generate(Supplier<T> s)
 */
public class InfiniteStreams {

    public static void main(String[] args) {
        Stream<Integer> infStream = Stream.generate(() -> {
            return (int) Math.random() * 10;
        });

        // Will keep printing until I kill it.
        infStream.forEach(System.out::println);
    }


}
