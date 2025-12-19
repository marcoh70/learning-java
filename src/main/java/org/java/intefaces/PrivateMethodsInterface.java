package org.java.intefaces;


/*
    Why 'private' interface methods?
    1. Reduce code duplication
    2. Improves encapsulation by hidding implementation details.
 */
public class PrivateMethodsInterface {

    interface InefficientTennis {
        static void forehand() {
            System.out.println("Move into position");
            System.out.println("Hitting a forehand");
            System.out.println("Move back into ready position");
        }

        default void backhand() {
            System.out.println("Move into position");
            System.out.println("Hitting a backhand");
            System.out.println("Move back into ready position");
        }

        default void smash() {
            System.out.println("Move into position");
            System.out.println("Hitting a smash");
            System.out.println("Move back into ready position");
        }
    }

    // Note: if 'hit' is simply 'private' and not 'private static' then 'forehand()' has an issue.
    // This is the same as with classes - instance to static is ok but not the other way around

    // 1.
    interface Tennis {
        private static void hit (String hit) {
            System.out.println("Move into position");
            System.out.println("Hitting a " + hit);
            System.out.println("Move back into ready position");
        }

        static void forehand() {
            hit("forehand");
        }

        default void backhand() {
            hit("backhand");
        }

        private void smash() {
            hit("smash");
        }

        //void volley() { hit("volley"); } - Not allowed since abstract method must not be implemented in a interface
    }

}

