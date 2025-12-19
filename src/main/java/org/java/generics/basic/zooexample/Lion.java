package org.java.generics.basic.zooexample;

public class Lion extends Animal implements Eat, Run{


    @Override
    public void eat() {
        System.out.println("Lion is eating");
    }

    @Override
    public void run() {
        System.out.println("Lion is running");
    }
}
