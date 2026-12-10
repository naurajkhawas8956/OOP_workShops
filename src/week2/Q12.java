package week2;

// Q12: Handling default method conflicts.
public class Q12 {

    // Interface A has a default show() method.
    interface A {
        default void show() {
            System.out.println("Show from A");
        }
    }

    // Interface B also has a default show() method (this creates a conflict).
    interface B {
        default void show() {
            System.out.println("Show from B");
        }
    }

    // C must override show() to solve the conflict, and uses A.super / B.super to call each version.
    static class C implements A, B {
        @Override
        public void show() {
            A.super.show();
            B.super.show();
        }
    }

    public static void main(String[] args) {
        // Calls the resolved show() method of C.
        C obj = new C();
        obj.show();
    }
}
