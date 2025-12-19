package org.java.generics.basic.zooexample;

public class Cage<E extends Animal & Eat & Run> {

    private E e;

    public void setE(E e) {
        this.e = e;
    }

    public E getE() {
        return this.e;
    }

    public void feed() {
        e.eat();
        e.run();
    }
}
