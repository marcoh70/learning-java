package org.java.collections;

import org.java.streams.streams_assignments.Book;

import java.util.*;

public class ComparingMultipleFields {

    public static void main(String[] args) {

        /*
            Comparing with multiple fields
         */

        List<Book> bookList = Arrays.asList(new Book("Java", 23.00), new Book("Python", 23.56),
                new Book("C++", 32.5), new Book("C++", 25.00));

        Comparator<Book> comparator = Comparator.comparing(Book::getTitle).thenComparingDouble(Book::getPrice);
        Collections.sort(bookList, comparator);
        bookList.forEach(System.out::println);

        /*
            The class book is not implementing the Comparable interface
            TreeSet requires the class that implements the Comparable interface
            This code will throw an ClassCastException since Book is not implementing the Comparable interface

            To fix it we are going to implements the comparator in creating time.
         */
        System.out.println("Implementing Comparator interface during TreeSet creation ============");
        Set<Book> bookSet = new TreeSet<>(Comparator.comparing(Book::getTitle));
        bookSet.add(new Book("Java", 23.00));
        bookSet.add(new Book("Python", 23.56));
        bookSet.add(new Book("C++", 32.5));
        bookSet.forEach(System.out::println);


    }
}
