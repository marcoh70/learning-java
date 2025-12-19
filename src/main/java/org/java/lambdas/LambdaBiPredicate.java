package org.java.lambdas;

import java.util.function.BiPredicate;

public class LambdaBiPredicate {

    public static void main(String[] args) {
        BiPredicate<String, Integer> biPredicate = (t, u) -> t.length() > u;
        LambdaBiPredicate lambdaBiPredicate = new LambdaBiPredicate();
        boolean result = lambdaBiPredicate.evaluate(biPredicate, "This is a practice", 10);
        System.out.println(result);
    }

    public <T,U> boolean evaluate(BiPredicate<T, U> biPredicate, T t, U u) {
        return biPredicate.test(t, u);
    }
}
