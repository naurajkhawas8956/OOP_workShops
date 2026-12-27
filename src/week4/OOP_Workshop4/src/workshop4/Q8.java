package workshop4;

public class Q8 {

    public static void run() {
        // Inner try handles its own error, outer try handles the rest
        try {
            try {
                System.out.println(10 / 0);
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: division by zero");
            }
            int[] a = new int[2];
            a[3] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: array index out of bounds");
        }
    }
}
