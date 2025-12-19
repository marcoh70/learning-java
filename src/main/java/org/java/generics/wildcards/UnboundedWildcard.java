package org.java.generics.wildcards;

import org.java.streams.streams_assignments.Book;
import org.java.streams.streams_assignments.Person;

import java.util.Arrays;
import java.util.List;

public class UnboundedWildcard {

    public static void showItems(List<?> items) {

        for (Object obj : items) {
            System.out.println(obj);
        }
        //items.add("New item"); - adding is not allowed in UnboundedWildcards
    }

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Sean", "Tony");
        showItems(names);

        List<Book> books = Arrays.asList(new Book("Java",55.00), new Book("Python",63.00));
        showItems(books);

        List<Person> people = Arrays.asList(new Person("Mark","Antony", 55),new Person("Kara","Simons",28));
        showItems(people);
    }
}
