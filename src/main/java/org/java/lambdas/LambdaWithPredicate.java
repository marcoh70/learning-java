package org.java.lambdas;

import java.util.function.Predicate;

public class LambdaWithPredicate {


    public static void main(String[] args) {
        Predicate<Integer> integerPredicate = (x) -> x > 0;
        Predicate<Double> doublePredicate = (x) -> x > 0;
        LambdaWithPredicate lambdaWithPredicate = new LambdaWithPredicate();
        System.out.println(lambdaWithPredicate.evaluateExpression(integerPredicate, -10));
        System.out.println(lambdaWithPredicate.evaluateExpression(doublePredicate, 10.25));

        Predicate<Integer> integerPredicate1 = (x) -> x > 0;
        System.out.println();;

        Predicate<Integer> isEven = (x) -> {
            if (x%2 == 0)
                return true;
            else
                return false;
        };
        System.out.println(lambdaWithPredicate.evaluateExpression(isEven,7));
        System.out.println(lambdaWithPredicate.evaluateExpression(isEven,4));
        Predicate<String> startWith = (s) -> s.startsWith("Mr.");
        System.out.println(lambdaWithPredicate.evaluateExpression(startWith,"Mr. Joe Bloggs"));
        System.out.println(lambdaWithPredicate.evaluateExpression(startWith,"Ms. Ann Bloggs"));

        Predicate<Persona> predicate = persona -> persona.age >= 18;
        predicate.test(new Persona(33, "Mike", 18.8));
        predicate.test(new Persona(13, "Ann", 1.4));

    }

    public <T> boolean evaluateExpression(Predicate<T> predicate, T t) {
        return predicate.test(t);
    }


}

class Persona implements Comparable<Persona>{
    Integer age;
    String name;
    double height;
    Persona(Integer age, String name, double height) {
        this.age = age;
        this.name = name;
        this.height = height;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public int compareTo(Persona o) {
        return this.age.compareTo(o.age);
    }

    public String toString() {
        return this.age +" - "+this.height+" - "+ this.name;
    }
}
