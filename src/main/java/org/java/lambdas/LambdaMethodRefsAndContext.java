package org.java.lambdas;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class LambdaMethodRefsAndContext {

    public static void main(String[] args) {

        Supplier<Integer> supplier = () -> Person.howMany();
        Supplier<Integer> supplier1 = Person::howMany;
        System.out.println(supplier.get());
        System.out.println(supplier1.get());

        Function<Person, Integer> personIntegerFunction = person -> Person.howMany(person);
        Function<Person, Integer> personIntegerFunction1 = Person::howMany;
        System.out.println(personIntegerFunction1.apply(new Person()));
        System.out.println(personIntegerFunction.apply(new Person()));

        BiFunction<Person, Person, Integer> biFunction = (p1, p2) -> Person.howMany(p1,p2);
        BiFunction<Person, Person, Integer> biFunction1 = Person::howMany;
        System.out.println(biFunction.apply(new Person(), new Person()));
        System.out.println(biFunction1.apply(new Person(), new Person()));

    }


}

class Person {
    public static int howMany(Person ... person) {
        return person.length;
    }
}
