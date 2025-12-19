package org.java.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/*
    Consumer<T> is a functional interface i.e. one abstract method
    method: void accept(T t);
    Used for: Use the parameter but not interested in return value
 */
public class LambdaConsumer {

    public static void main(String[] args) {

        Consumer<String> consumer = (s) -> System.out.println(s);
        Consumer<String> consumer1 = System.out::println;
        List<String> names = new ArrayList<>();
        names.add("Mary");
        names.add("Jon");
        names.forEach(consumer);
        names.forEach(consumer1);
    }
}
