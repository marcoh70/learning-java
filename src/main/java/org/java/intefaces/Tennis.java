package org.java.intefaces;

public interface Tennis {

    private static void hit(String hit) {
        System.out.println("Move into position");
        System.out.println("Hitting a " + hit);
        System.out.println("Move back into positions");
    }

    static void forehand() {
        hit("forehand");
    }

    default void smash() {
        hit("smash");
    }

    private void backhand() {
        hit("backhand");
    }
}
