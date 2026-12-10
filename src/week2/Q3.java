package week2;

// Q3: Hierarchical Inheritance (Dog and Cat extend Animal).
public class Q3 {

    // Parent class with a sound() method.
    static class Animal {
        void sound() {
            System.out.println("Animal makes a sound.");
        }
    }

    // Dog overrides sound() to print "Bark".
    static class Dog extends Animal {
        @Override
        void sound() {
            System.out.println("Bark");
        }
    }

    // Cat overrides sound() to print "Meow".
    static class Cat extends Animal {
        @Override
        void sound() {
            System.out.println("Meow");
        }
    }

    public static void main(String[] args) {
        // Create both objects and call their sound() methods.
        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.sound();
        cat.sound();
    }
}
