package org.java.streams;

import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectorsToMap {

    public static void main(String[] args) {

        Map<String, Integer> map = Stream.of("Cake", "Biscuits", "apple tart")
                .collect(Collectors.toMap(s -> s, s -> s.length()));
        System.out.println(map);


        /* ------------------------------------------------------------------------------------------------------------
        We want a map: Number of characters in dessert name -> dessert name
        However 2 of the dessert have the same length (cake and tart) and as length is our key,
        and we can't have duplicated keys, this leads to an exception as Java does not know what to do ..

        IllegalException: Duplicate key (Attempted merging values cake and tart)

        To get around this, we can supply a merge function, whereby we append the colliding keys values together.
         */

        Map<Integer, String> map1 =
                Stream.of("Cake", "Biscuits", "tart")
                        .collect(Collectors.toMap(s -> s.length(), // Key is the length
                                s -> s,                            // Value is the String
                                (s1, s2) -> s1 + "," + s2));       /* Merge function - what to do if we have duplicated
                                                                    keys - append the values */
        System.out.println(map1);


        /* -----------------------------------------------------------------------------------------------------------
        * The maps returned are HashMaps but this is not guaranteed.
        * What if we want a TreeMap implementation so our keys would be sorted.
        * The last argument caters for this
        * */
        TreeMap<String, Integer> map2 =
        Stream.of("cake", "biscuits", "apple tart", "cake")
                .collect(
                        Collectors.toMap(s -> s,
                                s -> s.length(),
                                (s1, s2) -> s1 + s2,
                                TreeMap::new)
                );
        System.out.println(map2);



    }
}
