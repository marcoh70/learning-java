package org.java.lambdas;

import java.util.function.Predicate;
import java.util.function.Supplier;

public class LambdaBoundMethodReferences {


    public static void main(String[] args) {

        // Supplier<T>
        // T get()
        String name = "Mr. Joe Doe";
        Supplier<String> stringSupplier = () -> name.toLowerCase(); // Lambda
        Supplier<String> stringSupplier1 = name::toLowerCase;       // Method reference

        System.out.println(stringSupplier.get());
        System.out.println(stringSupplier1.get());

        // Predicate<T>
        // boolean test(T t)
        Predicate<String> predicate = (t) -> name.startsWith(t);
        Predicate<String> predicate1 = name::startsWith;

        System.out.println(predicate.test("Mr"));
        System.out.println(predicate1.test("Ms."));

    }
}
