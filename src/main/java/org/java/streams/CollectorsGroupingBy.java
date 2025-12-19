package org.java.streams;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
    groupingBy():
        - tells collect() to group of th elements into a Map
        - takes a Function which determines the keys in the Map
        - Each value is a List of all entries that match that key.
          The list is a default, which can be changed
  */
public class CollectorsGroupingBy {

    public static void main(String[] args) {

        Stream<String> names = Stream.of("Joe", "Tom", "Tom", "Alan", "Peter");

        Map<Integer, List<String>> mapNames = names.collect(
                Collectors.groupingBy(String::length)
        );
        System.out.println(mapNames); // {3=[Joe, Tom, Tom], 4=[Alan], 5=[Peter]}


        /* -------------------------------------------------------------------------------------------------------------
            If we want to remove duplicates we can use set

            groupingBy() is overloaded to allow us to pass down a "downstream collector".
            This is a collector that does something special with the values.
         */

        Stream<String> names2 = Stream.of("Joe", "Tom", "Tom", "Alan", "Peter");
        Map<Integer, Set<String>> setNames =
                names2.collect(
                        Collectors.groupingBy(
                                String::length,     // key Function
                                Collectors.toSet()) // What to do with the values
                );
        System.out.println(setNames); // {3=[Joe, Tom], 4=[Alan], 5=[Peter]}


        /* -------------------------------------------------------------------------------------------------------------
            If we want to return a TreeMap

            There are no guarantees of the type of Map returned.
            What if we want to ensure we got back a TreeMap but leave the values a list.
            We can achieve this by using the (optional) map type supplier while passing down the toList() collector.
         */

        Stream<String> names3 = Stream.of("Joe", "Tom", "Tom", "Alan", "Peter");
        TreeMap<Integer, List<String>> treeMap =
                names3.collect(
                        Collectors.groupingBy(
                                String::length,     // Key Functions
                                TreeMap::new,       // Map type supplier, means the output type
                                Collectors.toList() // Downstream collector, what to do with the values
                        )
                );
        System.out.println(treeMap);                // {3=[Joe, Tom, Tom], 4=[Alan], 5=[Peter]}
        System.out.println(treeMap.getClass());     // class java.util.TreeMap
    }
}
