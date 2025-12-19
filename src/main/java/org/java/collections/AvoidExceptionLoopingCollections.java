package org.java.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class AvoidExceptionLoopingCollections {

    public static void main(String[] args) {


        //List<String> names = Arrays.asList("Marko","Paco","Tere","Lily"); // Here we are creating a immutable collection
        // names.add("Nacho"); -> this leads to a UnsupportedOperationException when modifying it

        List<String> names = new ArrayList<>(Arrays.asList("Marko","Paco","Tere","Lily")); // We wrap the inmutable collectin to avoid exception
        /* -------------------------------------------------------------------------------------------------------------
            To avoid the above exception we use the iterator
         */
        var it = names.listIterator();
        it.add("Peter"); // here we use the listIterator to add an element
//        for (var it = names.listIterator(); it.hasNext();) {
//            if (it.next().equals("Paco")) {
//                it.add("Peter");
//            }
//        }
        names.forEach(System.out::println);


        /* -------------------------------------------------------------------------------------------------------------
            Concurrency
         */
        System.out.println("Adding using CopyOnWriteArrayList =============");
        List<String> namesCopy = new CopyOnWriteArrayList<>(Arrays.asList("Marko","Paco","Tere","Lily"));
        namesCopy.add("Tito");
        namesCopy.forEach(System.out::println);
    }
}
