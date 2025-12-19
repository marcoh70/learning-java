package org.java.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/*

 */
public class IntermediateOperationFlatMap {

    public static void main(String[] args) {

        List<String> list1 = Arrays.asList("Seam", "Desmond");
        List<String> list2 = Arrays.asList("Mary", "Ann");
        List<String> list3 = Arrays.asList("Mark", "Shara");

        Stream<List<String>> listStream = Stream.of(list1, list2, list3);

        listStream.flatMap(List::stream)
                .sorted(Comparator.comparing(String::length))
                .forEach(System.out::println);

    }
}
