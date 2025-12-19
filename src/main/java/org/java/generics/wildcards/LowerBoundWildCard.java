package org.java.generics.wildcards;

import java.util.ArrayList;
import java.util.List;

import static org.java.generics.wildcards.WildcardDemo.printList;

public class LowerBoundWildCard {

    public static void main(String[] args) {
        List<? super Number> numbers1 = new ArrayList<>(); // List of Number and its subclasses
        numbers1.add(3d);
        numbers1.add(4d);
        numbers1.add(1);
        numbers1.add(2f);
        //printList(numbers1);
        numbers1.forEach(System.out::println);
        numbers1.get(1);
    }
}
