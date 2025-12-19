package org.java.generics.staticmethods;

public class Shape<T extends Draw> {

    T t1;
    T t2;

    public Shape(T t1, T t2) {
        this.t1 = t1;
        this.t2 = t2;
    }

    public T getT1() {
        return t1;
    }

    public void setT1(T t1) {
        this.t2 = t1;
    }

    public T getT2() {
        return t2;
    }

    public void setT2(T t2) {
        this.t2 = t2;
    }

    public static <T extends Draw> boolean shapeIsEquals(T shape1, T shape2) {
        return shape1.equals(shape2);
    }

}
