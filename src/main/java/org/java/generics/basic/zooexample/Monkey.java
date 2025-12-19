package org.java.generics.basic.zooexample;

public class Monkey extends Animal implements Eat, Run{

    @Override
    public void eat() {
        System.out.println("Monkey is eating");
    }

    @Override
    public void run() {
        System.out.println("Monkey is running");
    }
}
