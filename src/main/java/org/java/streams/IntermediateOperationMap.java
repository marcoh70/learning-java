package org.java.streams;

import org.java.streams.streams_assignments.Person;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class IntermediateOperationMap {

    public static void main(String[] args) {

        /*
            Example using map to add a new Person
         */

        List<Person> people = Arrays.asList(new Person("Bob","Burke",31),
                new Person("Paul","Peters",32), new Person("John","Castle",33));

        List<Person> newList = people.stream()
                .map(person -> person.getAge() > 31 ? person : new Person("Macarena", "Scott", 36))
                .toList();

        System.out.println(newList);

        /*
            Print even and odd numbers in a range
         */
        printOddOrEvenNumber();
    }

    public static void printOddOrEvenNumber() {

        IntStream.range(1,50)
                .boxed()
                .map(n -> n % 2 == 0 ? Optional.of(n) : Optional.empty())
                .forEach(optional ->
                        optional.ifPresentOrElse(
                                num -> System.out.println(num + "is Even"),
                                () -> System.out.println("Number is odd")
                        ));

        Map<String, List<Integer>> oddsEvens = IntStream.rangeClosed(1,50)
                .boxed()
                .collect(Collectors.groupingBy(
                        n -> n % 2 == 0 ? "Even" : "Odd",
                        Collectors.toList()
                ));
        oddsEvens.entrySet()
                .stream()
                .forEach(kv -> System.out.println(kv.getKey()+"-"+kv.getValue()));

    }
}
