package org.java.generics.staticmethods;

public class Notebook {

    public static void main(String[] args) {
        Circle c = new Circle();
        Circle c1 = new Circle();
        Circle c2 = c1;
        Shape<Circle> shapes = new Shape<>(c, c1);
        System.out.println(Shape.shapeIsEquals(c2, c1));
    }
}
