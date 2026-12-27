package workshop4;

public class Q11 {

    public static void run() {
        // finally runs whether an exception happens or not
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught");
        } finally {
            System.out.println("finally block executed");
        }
    }
}
