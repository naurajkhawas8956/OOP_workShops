package week2;

// Q1: Single Inheritance (Car inherits from Vehicle).
public class Q1 {

    // Parent class with a start() method.
    static class Vehicle {
        void start() {
            System.out.println("Vehicle started.");
        }
    }

    // Car inherits from Vehicle and overrides start().
    static class Car extends Vehicle {
        @Override
        void start() {
            System.out.println("Car started.");
        }
    }

    public static void main(String[] args) {
        // Create a Car object and call its start() method.
        Car car = new Car();
        car.start();
    }
}
