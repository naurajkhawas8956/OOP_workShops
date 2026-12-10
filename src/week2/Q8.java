package week2;

// Q8: Abstract class with a concrete method and an abstract method.
public class Q8 {

    // Abstract class with one normal method and one abstract method.
    static abstract class Appliance {
        void turnOn() {
            System.out.println("Appliance is turned on.");
        }

        abstract void operate();
    }

    // WashingMachine must implement operate().
    static class WashingMachine extends Appliance {
        @Override
        void operate() {
            System.out.println("Washing machine is washing clothes.");
        }
    }

    public static void main(String[] args) {
        // turnOn() comes from Appliance, operate() comes from WashingMachine.
        WashingMachine wm = new WashingMachine();
        wm.turnOn();
        wm.operate();
    }
}
