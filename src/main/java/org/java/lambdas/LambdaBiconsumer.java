package org.java.lambdas;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class LambdaBiconsumer {

    public static void main(String[] args) {

        BiConsumer<String, Integer> print = (s,i) -> System.out.println("Key:"+s+" - Value:"+i);
        Map<String, Integer> map = new HashMap<>();
        BiConsumer<String, Integer> lambdaBiconsumer = (s, i) -> map.put(s, i);
        lambdaBiconsumer.accept("Pedro",10);
        lambdaBiconsumer.accept("Tito", 11);
        //map.forEach(print);

        mapSample();
    }

    public static void mapSample() {
        Map<String, String> statesCapital = new HashMap<>();
        System.out.println(statesCapital.put("Veracruz", "Xalapa"));
        System.out.println(statesCapital.put("Puebla", "Puebla"));
        System.out.println(statesCapital.put("Veracruz", "Xalapa"));
    }
}
