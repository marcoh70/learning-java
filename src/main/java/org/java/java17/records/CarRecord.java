package org.java.java17.records;

public record CarRecord(String regNumber, String owner) {

    // private final int age; // instance fields mst be listed in constructor signature above

    public static final String currentYear = "23"; // static final attributes are allowed

    // We can define instance methods
    public boolean isNewCar() {
        return regNumber().substring(0,2).equals(currentYear);
    }

    // static methods are allowed
    public static CarRecord createBlankRecord() {
        return new CarRecord("", "");
    }

    // Custom Canonical constructor
//    public CarRecord(String regNumber, String owner) {
//        if (regNumber.length() <= 4) {
//            throw new IllegalArgumentException();
//        }
//        this.regNumber = regNumber;
//        this.owner = owner;
//    }

    // Custom Compact constructor
    public CarRecord {
        if (regNumber.length() <= 4) {
            throw new IllegalArgumentException();
        } else {

        }
    }

    // Override fields
    @Override
    public String owner() {
        return owner.toUpperCase();
    }


}
