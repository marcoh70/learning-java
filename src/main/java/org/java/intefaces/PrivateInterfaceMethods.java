package org.java.intefaces;

// 2.
public class PrivateInterfaceMethods {
    public static void main(String[] args) {
        // The 'hit()' method is hidden/inaccessible i.e. the underlying implementation is hidden
        // from the user of the interface.
        Tennis tennis = new ProfessionalTennis();

        tennis.smash();
    }
}
