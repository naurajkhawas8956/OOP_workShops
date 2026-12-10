package week2;

// Q5: Access the parent class constructor using super().
public class Q5 {

    // Parent class constructor prints a message.
    static class Animal {
        Animal() {
            System.out.println("Animal created");
        }
    }

    // Dog calls the parent constructor using super().
    static class Dog extends Animal {
        Dog() {
            super(); // runs the Animal constructor first
            System.out.println("Dog created");
        }
    }

    public static void main(String[] args) {
        // Output order: "Animal created" and then "Dog created".
        Dog dog = new Dog();
    }
}
