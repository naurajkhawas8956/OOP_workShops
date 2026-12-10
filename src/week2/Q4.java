package week2;

// Q4: Hybrid Inheritance (class + interface together).
public class Q4 {

    // Interface with one abstract method.
    interface Flyable {
        void fly();
    }

    // Bird implements the Flyable interface.
    static class Bird implements Flyable {
        @Override
        public void fly() {
            System.out.println("Bird is flying.");
        }
    }

    // Animal has a normal method eat().
    static class Animal {
        void eat() {
            System.out.println("Animal is eating.");
        }
    }

    // Eagle extends a class (Animal) and implements an interface (Flyable).
    static class Eagle extends Animal implements Flyable {
        @Override
        public void fly() {
            System.out.println("Eagle is flying high.");
        }
    }

    public static void main(String[] args) {
        // Eagle can call eat() from Animal and fly() from Flyable.
        Eagle eagle = new Eagle();
        eagle.eat();
        eagle.fly();
    }
}
