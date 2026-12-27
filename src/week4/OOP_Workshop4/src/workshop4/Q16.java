package workshop4;

public class Q16 {

    // Catch the exception, do something, then throw it again
    static void process() {
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Caught in process(), rethrowing");
            throw e;
        }
    }

    public static void run() {
        // Handle the rethrown exception
        try {
            process();
        } catch (ArithmeticException e) {
            System.out.println("Caught again in run(): " + e.getMessage());
        }
    }
}
