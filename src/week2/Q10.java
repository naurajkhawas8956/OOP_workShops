package week2;

// Q10: Multiple interfaces implementation.
public class Q10 {

    // First interface: swimming ability.
    interface Swimable {
        void swim();
    }

    // Second interface: flying ability.
    interface Flyable {
        void fly();
    }

    // Duck implements both interfaces, so it must define both methods.
    static class Duck implements Swimable, Flyable {
        @Override
        public void swim() {
            System.out.println("Duck is swimming.");
        }

        @Override
        public void fly() {
            System.out.println("Duck is flying.");
        }
    }

    public static void main(String[] args) {
        // Call both methods on the Duck object.
        Duck duck = new Duck();
        duck.swim();
        duck.fly();
    }
}
