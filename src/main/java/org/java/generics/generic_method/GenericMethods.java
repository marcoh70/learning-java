package org.java.generics.generic_method;

public class GenericMethods {

    class MyGeneric<T> {
        T t;
        public MyGeneric(T t) {
            this.t = t;
        }
        public void setT(T t) {
            this.t = t;
        }
        public T getT() {
            return this.t;
        }
    }

    class Register<T,U,V> {
        T t;
        U name;
        V age;

        public Register(T t, U u, V v) {
            this.t = t;
            this.name = u;
            this.age = v;
        }

        public T getT() {
            return t;
        }

        public void setT(T t) {
            this.t = t;
        }

        public U getName() {
            return this.name;
        }

        public void setU(U u) {
            this.name = u;
        }

        public V getAge() {
            return age;
        }

        public void setV(V v) {
            this.age = v;
        }
    }

    public <T> void genericMethod(T t) {
        MyGeneric<T> myGen = new MyGeneric<>(t);
        System.out.println(myGen.getT());
    }

    public <T> MyGeneric<T> createGeneric(T t) {
        return new MyGeneric<>(t);
    }

    public <T,U,V> void register(T t, U u, V v) {
        Register r = new Register(t, u, v);
        System.out.println("Animal name: " + r.getName() + " age: " + r.getAge());
    }

    public static void main(String[] args) {

        Integer x =10;
        int y = 10;
        System.out.println(x.equals(y));

        GenericMethods gm = new GenericMethods();

        gm.genericMethod("My generic method");

        MyGeneric mgs = gm.createGeneric("My generic");
        System.out.println(mgs.getT());

        mgs = gm.createGeneric(10);
        System.out.println(mgs.getT());


    }
}
