package org.java.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class ConstructorMethodReference {

    public static void main(String[] args) {


        Supplier<StringBuilder> builderSupplier = () -> new StringBuilder();
        StringBuilder builder = builderSupplier.get();
        builder.append("Something");

        Supplier<StringBuilder> builderSupplier1 = StringBuilder::new;
        StringBuilder builder1 = builderSupplier1.get();
        builder1.append("Happening");

        // If we need to pass something as parameter we can use the function
        Function<Integer, List<String>> function = x -> new ArrayList<>(x);
        Function<Integer, List<String>> function1 = ArrayList::new;

        List<String> list = function.apply(10);
        System.out.println(list.size());

        List<String> list1 = function1.apply(5);
        System.out.println(list1.size());

    }
}
