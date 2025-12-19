package org.java.generics.interfaces;

interface Moveable<T> {
    void move(T t);
}
class Cat {}
class Dog {}

class MoveFeline implements Moveable<Cat> {
    public void move(Cat c) {}
}

class MoveCanine implements Moveable<Dog> {
    public void move(Dog dog){}
}

class SomeMoveable<T> implements Moveable<T> {
    @Override
    public void move(T t) {}
}
public class GenericInterface {

    public static void main(String[] args) {

        new MoveFeline().move(new Cat());
        new MoveCanine().move(new Dog());
        new SomeMoveable<Cat>().move(new Cat());
        new SomeMoveable<Dog>().move(new Dog());
    }
}
