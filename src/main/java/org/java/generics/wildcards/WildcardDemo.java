package org.java.generics.wildcards;


import java.util.ArrayList;
import java.util.List;

// Wildcards are used to accept any type of object but only for reading
public class WildcardDemo {

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Marko");
        names.add("Kara");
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
    public static void printList(List<?> elements) {
        // As long as we read it will be allowed
        elements.forEach(System.out::println);

        // It doesn't allow to write because compiler doesn't know what type it is
        // The following line shows an error
        //elements.add("Sara");
    }

}
