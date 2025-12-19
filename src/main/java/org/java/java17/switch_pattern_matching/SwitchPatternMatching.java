package org.java.java17.switch_pattern_matching;

/*

    To enable preview
    File -> Settings -> Build, Execution, Deployment -> Java Compiler : in 'Target Compiler Version' = 17 or 21
    File -> Project Structure -> project: in 'Language level' = {java version} (preview) Pattern Matching for Switch
    File -> Modules: in 'Language level' = {java version} (preview) Pattern Matching for Switch
    Edit Configuration -> in 'Arguments to your application' = --enable-preview

 */

enum Direction {NORTH, SOUTH, EAST, WEST}

public class SwitchPatternMatching {

    public static void main(String[] args) {
        // Regular switch expression
        Direction d = Direction.EAST;
        int numletters = 0;
        switch (d) {
            case NORTH:
            case SOUTH:
                numletters = 5;
                break;
            case EAST:
            case WEST:
                numletters = 4;
                break;
        }
        System.out.println(numletters);

        // Matching pattern
        switch (d) {
            case NORTH,SOUTH -> numletters = 5;
            default -> numletters = 4;
        }
        System.out.println(numletters);

        whatType(null);

    }

    public static void whatType(Object o) {

        switch (o) {
            case Integer i -> System.out.println(i + " is an integer");
            case String s -> System.out.println(s + " is a String");
            case null -> System.out.println("Value is null");
            default -> System.out.println("Value is not recognized");
        }
    }

    public static void infoOnType(Object o) {
        switch (o) {
            case String s && s.startsWith("A") -> System.out.println("String beggining with A: " + s);
            case Integer i && i.intValue() > 10 -> System.out.println("Value gt 10: " + i);
            case null -> System.out.println("Value is null");
            default -> System.out.println("Value not recognized");
        }
    }

}
