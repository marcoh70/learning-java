package org.java.java17.records;

public class RecordMain {

    public static void main(String[] args) {

        CarRecord carRecord = new CarRecord("23YHZ567", "Marko");

        System.out.println(carRecord.isNewCar());

        System.out.println(CarRecord.currentYear);

        System.out.println(carRecord.owner());

    }
}
