package org.java.java17.records;

public class Car {
    private String numRegister;
    private static final String currentYear = "23";

    public boolean isNewCar() {
        return this.numRegister.substring(0,2).equals(currentYear);
    }
}
