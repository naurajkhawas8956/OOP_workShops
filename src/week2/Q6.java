package week2;

// Q6: Access the parent class method using super.start().
public class Q6 {

    // Parent class with a start() method.
    static class Vehicle {
        void start() {
            System.out.println("Vehicle started.");
        }
    }

    // Car overrides start() and also calls the parent version with super.start().
    static class Car extends Vehicle {
        @Override
        void start() {
            super.start(); // call Vehicle's start()
            System.out.println("Car started.");
        }
    }

    public static void main(String[] args) {
        // Both the parent message and the child message will print.
        Car car = new Car();
        car.start();
    }
}
