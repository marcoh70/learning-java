package org.java.java21.record_pattern;

public record RecordPattern(String name, Integer age) {

    public static void main(String[] args) {
        records ();
    }

    public static void records () {

        System.out.println("Record Pattern ..............................");
        RecordPattern person = new RecordPattern("Joe Blogs", 22);
        System.out.println(person);
        System.out.println(person.name + ";" + person.age);
        patternMatching(person);
        patternMatching("abc");


        Pair<String> pairs = new Pair<>("Sean", "Kennedy");
        Pair<Integer> pairI = new Pair<>(10, 20);
        patternMatching(pairs);
        patternMatching(pairI);
        RecordPattern recordPattern = new RecordPattern("Marko", 54);
        System.out.println("Non nesting ....................................");
        nonNesting(recordPattern);
        Player p1 = new Player(recordPattern, Ability.AVERAGE);
        Player p2 = new Player(person, Ability.STRONG);
        Doubles d = new Doubles(p1, p2);
        System.out.println("Nesting .......................................");
        nesting(d);
    }

    public static void patternMatching(Object obj) {
        // 'RecordPattern person' is a 'type pattern'. At runtime, 'pattern matching' is performed by instance of
        // to see if 'obj' is referring to a Person object;
        // if so, 'person' is made ot refer to that Person object
        if (obj instanceof RecordPattern person) {
            System.out.println("Pattern record:" + person.name + "; " + person.age);
        } else if (obj instanceof Pair pair) {
            System.out.println("Pattern record: " + pair.x() + "; " + pair.y());
        }
    }

    public static void nonNesting(Object obj) {
        // Person (String s, Integer age) is a 'record pattern' which does 2 things:
        //  1. Tests whether the object is of type Person (as usual)
        //  2. Extracts the records components by invoking the component accessor methods on our behalf.
        if (obj instanceof RecordPattern(String s, Integer nAge)) {
            System.out.println(s + ";" + nAge);
        }
    }

    public static void nesting(Doubles dbles) {
        if (dbles instanceof Doubles(Player(RecordPattern rp, Ability ability) pl1, Player p2)) {
            System.out.println(rp.name + "; " + rp.age + "; " + ability.name());
        }
    }
}

enum Ability{WEAK, AVERAGE, STRONG}
record Player(RecordPattern person, Ability ability) {}
record Doubles(Player p1, Player p2) {}

record Pair<T> (T x, T y) {}

