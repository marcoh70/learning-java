package org.java.streams;

/*

    Partitioning is a special case of grouping where there are two possible groups - true and false.
    The keys will be the booleans true and false.
 */

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectorsPartitioningBy {

    public static void main(String[] args) {

        Stream<String> names =
                Stream.of("Thomas", "Teresa", "Mike", "Alan", "Peter", "Alan", "Teresa");

        Map<Boolean, List<String>> map =
        names.sorted()   // Sorting the list
                .collect(
                    Collectors.partitioningBy(s -> s.startsWith("T"))
                );
        System.out.println(map); // {false=[Alan, Alan, Mike, Peter], true=[Teresa, Teresa, Thomas]}


        /* -------------------------------------------------------------------------------------------------------------
            We can change the value type of the returned Map for example from list to Set
         */

        Stream<String> names2 =
                Stream.of("Thomas", "Teresa", "Mike", "Alan", "Peter", "Teresa", "Alan");

        Map<Boolean, Set<String>> mapSet =
                names2.sorted()  // Applying a sor
                        .collect(
                            Collectors.partitioningBy(
                                s -> s.startsWith("T"),
                                Collectors.toSet()
                        )
                );
        System.out.println(mapSet); // {false=[Mike, Alan, Peter], true=[Thomas, Teresa]}

        /*
            names2 is not sorted because the Set doesn't keep an insertion order
         */
    }
}
