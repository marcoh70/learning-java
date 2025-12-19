package org.java.java17.sealed_classes;

public class SealedClasses {


}

sealed interface Driveable permits Vehicle{}

sealed class Vehicle implements Driveable permits Car {}

sealed class Car extends Vehicle permits Ford{}

// we use final because when we use sealed compiler asks to have inherited classes
final class Ford extends Car { }