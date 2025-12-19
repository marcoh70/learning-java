package org.java.lambdas;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class LambdaFinalAndEffectivelyFinal {

    String name = "";

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("John");
        int x = 12;
        Predicate<String> lambda = s -> {
            new LambdaFinalAndEffectivelyFinal().name = "Kennedy";
            System.out.println("x == "+x);
            return s.isEmpty() && x % 2 == 0;
        };

        filterData(names, lambda);
        System.out.println(names);
    }

    private static void filterData(List<String> names, Predicate<String> lambda) {

        Iterator<String> i = names.iterator();
        while ( i.hasNext()) {
            if (lambda.test(i.next())) {
                i.remove();
            }
        }
    }


}
