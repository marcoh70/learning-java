package org.java.streams;

import java.util.Arrays;
import java.util.List;

/*
    Elements in the stream are processed vertically
    as you can see in the printing part, bellow comments
    Not all the elements in the stream are processed since each element
    is processed vertically.
    The instruccion Limit in line 29 is avoiding to process all the results
    since the condition has been complied.
 */
public class LazyStreams {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("April", "Ben", "Charlie", "David", "Benildus", "Christian");

        names.stream()
                .peek(System.out::println)
                .filter(s -> {
                    System.out.println("Filter 1: " +s);
                    return s.startsWith("B") || s.startsWith("C");
                })
                .filter(s -> {
                    System.out.println("Filter 2: "+s);
                    return s.length() > 3;
                })
                .limit(1)
                .forEach(System.out::println);
    }

    /* Printing */
    /*
    April
    Filter 1: April
    Ben
    Filter 1: Ben
    Filter 2: Ben
    Charlie
    Filter 1: Charlie
    Filter 2: Charlie
    Charlie
     */
}
