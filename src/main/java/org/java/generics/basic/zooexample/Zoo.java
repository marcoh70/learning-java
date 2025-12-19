package org.java.generics.basic.zooexample;

public class Zoo {

    public static void main(String[] args) {
        Cage<Monkey> monkeyCage = new Cage<>();
        monkeyCage.setE(new Monkey());
        Monkey m =monkeyCage.getE();
        m.eat();
        m.run();
        Cage<Lion> lionCage = new Cage<>();
        lionCage.setE(new Lion());
        Lion l = lionCage.getE();
        l.eat();
        l.run();
    }
}
