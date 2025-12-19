package org.java.collections;

import org.java.streams.streams_assignments.Book;

import java.util.*;

public class CollectionBinarySearch {

    public static void main(String[] args) {

        /* -------------------------------------------------------------------------------------------------------------
            To execute a BinarySearch in a Collections, it must be sorted before.
         */
        List<Book> bookList = Arrays.asList(new Book("Java", 23.00), new Book("Python", 23.56),
                new Book("C++", 32.5), new Book("C++", 25.00));
        Comparator<Book> comparator = Comparator.comparing(Book::getTitle);
        Collections.sort(bookList, comparator);


        /* -------------------------------------------------------------------------------------------------------------
            In the case the Collection is not sorted we need to pass as 3rd. parameter a Comparator.
         */
        int index = Collections.binarySearch(bookList, new Book("C++", 25.00), comparator);
        System.out.println(bookList.get(index));

    }
}
