package week2;

// Q9: Basic interface implementation.
public class Q9 {

    // Our own Runnable interface (it is used instead of java.lang.Runnable inside this class).
    interface Runnable {
        void run();
    }

    // Car implements the interface and defines run().
    static class Car implements Runnable {
        @Override
        public void run() {
            System.out.println("Car is running.");
        }
    }

    public static void main(String[] args) {
        // Create a Car object and call run().
        Car car = new Car();
        car.run();
    }
}
