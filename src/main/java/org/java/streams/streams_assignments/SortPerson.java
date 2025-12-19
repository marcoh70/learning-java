package org.java.streams.streams_assignments;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SortPerson {

    /*
        There are several parts to this:
        a. Using 1, 2 and 3 create a List of Integers.
        (QID 2.1738)
        i. Stream the list and calculate the sum, using the sum() method from IntStream.
        ii. Stream the list again and calculate the maximum value, using the max() method from
        IntStream.
        b. Given the Person class (in the zip file), declare a List typed for Person with the following
        Person’s:
        i. “Alan”, “Burke”, 22
        ii. “Zoe”, “Peters”, 20
        iii. “Peter”, “Castle”, 29
        Using the max(Comparator) from Stream, calculate the oldest person in the list.
        c. Using 10, 47, 33 and 23 create a List of Integers. Stream the list and using the following
        versions of reduce(), calculate the maximum value:
        i. Optional<T> reduce(BinaryOperator<T> accumulator)
        ii. T reduce(T identity, BinaryOperator<T> accumulator)
     */

    public static void main(String[] args) {
        List<Person> people = Arrays.asList(new Person("Alan","Burke",22),
        new Person("Zoe","Peters",29), new Person("Peter","Castle",29));

        Optional<Person> olderPerson = people.stream()
                .max(Comparator.comparing(Person::getAge));
        System.out.println(olderPerson);

        Stream<Integer> intStream = Stream.of(10,47,33,23);
        IntStream.of(10,47,33,23)
                .reduce((n1,n2) -> n1 - n2)
                .ifPresent(System.out::println);

        sorPersonByAge();

    }

    /* -----------------------------------------------------------------------------------------------------------------
        Given the Person class (in the zip file),  declare a List typed for Person with the following Person’s:
        a. name=”Bob”, age=31
        b. name=”Paul”, age=32
        c. name=”John”, age=33
        Pipeline the following where the return type is double:
         stream the people
         filter the stream for Person’s whose age is < 30
         map to int primitives
         calculate the average age.
     */

    public static void sorPersonByAge() {
        System.out.println("Sort Person by age ---------------------------------");
        List<Person> people = Arrays.asList(new Person("Bob","Burke",31),
                new Person("Paul","Peters",32), new Person("John","Castle",33));

        OptionalDouble ageAverage = people.stream()
                .filter(person -> person.getAge() < 30)
                .mapToInt(Person::getAge)
                .average();
        ageAverage.ifPresentOrElse(
                age -> System.out.println("Value is prenset" + age),
                () -> System.out.println("Value is not present")
        );

        /*
            Example using map to add a new Person
         */
        System.out.println("Adding a new person");
        List<Person> newList = people.stream()
                .map(person -> person.getAge() > 31 ? person : new Person("Macarena", "Scott", 36))
                .toList();
                //.forEach(System.out::println);
        System.out.println(newList);
    }
}
