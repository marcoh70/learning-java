package org.java.collections;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class CollectionsBasis {

    public static void main(String[] args) {

        Collection<String> strings = List.of("Marko", "Tony", "Sasha", "Kara");

        factoryMethods();

    }

    public static void factoryMethods() {

        String[] array = new String[]{"Alpha", "Beta", "Charlie"};
        List<String> asList = Arrays.asList(array);
        List<String> of = List.of(array);
        List<String> copy = List.copyOf(asList);

        array[0] = "Echo";

        System.out.println("asList =======");
        asList.forEach(System.out::println);
        System.out.println("of =======");
        of.forEach(System.out::println);
        System.out.println("copy =======");
        copy.forEach(System.out::println);
    }

}
