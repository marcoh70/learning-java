package org.java.generics.wildcards;

import java.util.ArrayList;
import java.util.List;

// Upper bound wildcard is used to restrict the type of object to a super type
// We want to print all the elements of a list that is a subclass of Number
public class UpperBoundWildCard {

    public static void main(String[] args) {
        List<Double> names = new ArrayList<>();
        names.add(3d);
        names.add(4d);
        printList(names);
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        printList(numbers);
    }


    /**
     * Prints the elements of the list to the console.
     * @param elements List of elements to be printed. The type of elements is unknown.
     */
    public static void printList(List<? extends Number> elements) {
        // As long as we read it will be allowed
        elements.forEach(System.out::println);
        // It doesn't allow to write because compiler doesn't know what type it is
        // The following line shows an error
        //elements.add(5d);
    }
}
