package org.java.lambdas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.*;

public class LambdasAndMethodReferenceLab {

    public static void main(String[] args) {
        //staticMR();
        //boundMR();
        //unBoundMR();
        constructorMR();
    }


    public static void staticMR() {
        List<Integer> integers = Arrays.asList(1,2,7,4,5);
        Consumer<List<Integer>> integersSorteConsumer = (list) -> list.sort(Comparator.comparing(Integer::intValue));
        integersSorteConsumer.accept(integers);
        integers.forEach(System.out::println);

    }

    public static void boundMR() {

        System.out.println("------- boundMR -------------------");
        String var = "Mr. Joe Bloggs";
        Predicate<String> predicate = s -> var.startsWith(s);
        System.out.println(predicate.test("Mr."));
        System.out.println(predicate.test("Ms."));

        BiPredicate<String, String> predicate1 = (s1, s2) -> s1.startsWith(s2);
        System.out.println(predicate1.test(var, "Mr."));
        System.out.println(predicate1.test(var, "Ms."));

        BiPredicate<String, String> predicate2 = String::startsWith;
        System.out.println(predicate2.test(var, "Mr."));
        System.out.println(predicate2.test(var, "Ms."));
    }

    public static void unBoundMR() {
        Predicate<String> stringPredicate = s -> s.isEmpty();
        Predicate<String> stringPredicate1 = String::isEmpty;

        System.out.println(stringPredicate.test(""));
        System.out.println(stringPredicate1.test("yzx"));
    }

    public static void constructorMR() {
        Supplier<List<String>> lista = () -> new ArrayList<>();
        List<String> list = lista.get();
        list.add("Lambda");
        Supplier<List<String>> listMr = ArrayList::new;
        list = listMr.get();
        list.add("LambdaMR");
        list.forEach(System.out::println);
        Function<Integer, List<String>> bifunctionString = (i) -> new ArrayList<>(i);
        list = bifunctionString.apply(10);
        list.add("Function and Lambda");
        list.forEach(System.out::println);
        Function<Integer, List<String>> bifunctionStringMr = ArrayList::new;
        list = bifunctionStringMr.apply(10);
        list.add("Function and MR");
        list.forEach(System.out::println);

    }
}
