package org.java.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/*
    Function<T> is a functional interface i.e. one abstract method.
    Method: R apply(T t)
    Used for: Transform the input into an output (types can be different;

    First parameter is the input type
    Second parameter is the output type

 */
public class LambdaFunction {

    public static void main(String[] args) {

        Function<String, Integer> function = (s) -> s.length();

        System.out.println("Function length "+ function.apply("Example  "));

        Function<Integer, String> function1 = (i) -> "Number is:"+i;
        System.out.println(function1.apply(25));
        List<Persona> listPeople = new ArrayList<>();
        Function<List<Persona>, List<Persona>> personaFunction = l1 -> {
            Iterator<Persona> it = getPeople().iterator();
            while (it.hasNext()) {
                l1.add(it.next());
            }
            return l1;
        };
        Supplier<Comparator<Persona>> comp = () -> Comparator.comparing(Persona::getAge);
        personaFunction.apply(listPeople);
        sortAge(listPeople, comp);
        listPeople.forEach(System.out::println);
    }

    private static List<Persona> getPeople() {

        List<Persona> result = new ArrayList<>();

        result.add(new Persona(33, "Mike",  1.8));

        result.add(new Persona(25,"Mary",  1.4));

        result.add(new Persona(34,"Alan",  1.7));

        result.add(new Persona(30,"Zoe",  1.5));

        return result;

    }



    private static void sortAge(List<Persona> list, Supplier<Comparator<Persona>> age) {
        list.sort(age.get());
    }

    private static void sortName(List<Persona> list) {
        list.sort(Comparator.comparing(Persona::getName));
    }

    private static void sortHeigh(List<Persona> list) {
        list.sort(Comparator.comparing(Persona::getHeight));
    }
}
