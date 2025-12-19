package org.java.streams.streams_assignments;

import java.util.*;
import java.util.stream.Collectors;

public class SortBook {

    /* -----------------------------------------------------------------------------------------------------------------
        Given the Book class (in the zip file),  declare a List typed for Book with the following Book’s:
        a. title=”Thinking in Java”, price=30.0
        b. title=”Java in 24 hrs”, price=20.0
        c. title=”Java Recipes”, price=10.0
        Stream the books and calculate the average price of the books whose price is > 10.
        Change the filter to books whose price is > 90. Ensure you do not get an exception.
     */

    public static void main(String[] args) {

        List<Book> bookList = Arrays.asList(new Book("Thinking in Java", 30.0), new Book("Java in 24 hrs.", 20.0),
                new Book("Java recipes", 10.0));

        OptionalDouble optionalDouble = bookList.stream()
                .mapToDouble(Book::getPrice)
                .filter(p -> p > 10)
                .average();
        optionalDouble.ifPresent(System.out::println);

        OptionalDouble optionalDouble1 = bookList.stream()
                .mapToDouble(Book::getPrice)
                .filter(p -> p > 90)
                .average();
        optionalDouble1.ifPresent(System.out::println);

        sortBooks();

        duplicateBookTitle();

    }

    /* -----------------------------------------------------------------------------------------------------------------
         Given the Book class (in the zip file),  declare a List typed for Book with the following Book’s:
        a. title=”Atlas Shrugged”, price=10.0
        b. title=”Freedom at Midnight”, price=5.0
        c. title=”Gone with the wind”, price=5.0
        Stream the books and instantiate a Map named ‘bookMap’ that maps the book title to its price. To do
        this use the collect(Collectors.toMap(Function fnToGetKey, Function fnToGetValue)). Iterate
        through ‘bookMap’ (using the Map forEach(BiConsumer) method).  The BiConsumer only outputs
        prices where the title begins with “A”.
     */
    public static void sortBooks() {
        List<Book> bookList = Arrays.asList(new Book("Atlas Shrugged", 10.0),
                new Book("Freedom at midnigth", 5.0), new Book("Gone with the wind", 5.0));


        Map<String, Double> mapBook = bookList.stream()
                .collect(Collectors.toMap(Book::getTitle, Book::getPrice));
        mapBook.entrySet()
                .stream()
                .filter(b -> b.getKey().startsWith("A"))
                .forEach(System.out::println);
    }

    /* -----------------------------------------------------------------------------------------------------------------
        Given the Book class (in the zip file),  declare a List typed for Book with the following Book’s:
        a. title=”Gone with the wind”, price=5.0
        b. title=”Gone with the wind”, price=10.0
        c. title=”Atlas shrugged”, price=15.0
        In a pipeline which has no return type:
         stream the books
        (QID 2.1847)
         using the collect() method, generate a Map that maps the book title to its price
         using forEach(), output the title and price of each entry in the map
        What happened and why? Fix this by using the Collectors.toMap(Function, Function,
BinaryOperator) method.

     */

    public static void duplicateBookTitle() {
        List<Book> bookList = Arrays.asList(new Book("Atlas Shrugged", 10.0),
                new Book("Gone with the wind", 10.0), new Book("Gone with the wind", 5.0));
        System.out.println("*******************************");
        bookList.stream()
                .collect(Collectors.toMap(Book::getTitle,
                                          Book::getPrice,
                                (b1,b2) -> b1*b2)

                        )
                .forEach((t,p) -> System.out.println(t +"-"+p));
    }
}
