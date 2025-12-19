package org.java.streams.streams_assignments;

import java.util.Arrays;
import java.util.stream.Stream;

public class FlattenList {

    /*
         Generate a Stream<List<String>> using the Stream.of(Arrays.asList(“a”, “b”), Arrays.asList(“a”,
        “c”)) method call. Filter the stream so that only list’s that contain “c” make it through the filter.
        Flatten the Stream<List<String>> to a Stream<String> using the flatMap() operation. Note that
        flapMap() states in the API “Each mapped stream is closed after its contents have been placed into
        this [new] stream.”. Use forEach() to output the new stream.
     */

    public static void main(String[] args) {

        Stream.of(Arrays.asList("a","b"), Arrays.asList("a","c"))
                .flatMap(l -> l.stream())
                .filter(s -> s.startsWith("c"))
                .forEach(System.out::println);

    }
}
