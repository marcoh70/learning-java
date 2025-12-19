package org.java.java21.sequence_collections;

import java.util.*;

public class SequenceCollections {

    public static void main(String[] args) {

        List lista = new ArrayList();
        lista.getFirst();
        lista.getLast();
        lista.reversed();

        SortedSet set =  new TreeSet();

        Map map = new HashMap();
        SortedMap mapsorted = new TreeMap();
        NavigableMap navigableMap = new TreeMap();
        navigableMap.reversed();
        navigableMap.firstEntry();
        navigableMap.lastEntry();
        navigableMap.pollFirstEntry();
        navigableMap.pollLastEntry();
    }
}
