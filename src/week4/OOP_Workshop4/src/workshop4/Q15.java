package workshop4;

public class Q15 {

    // The exception starts here
    static void method3() throws Exception {
        throw new Exception("Error from method3");
    }

    // These methods pass the exception to their caller using throws
    static void method2() throws Exception {
        method3();
    }

    static void method1() throws Exception {
        method2();
    }

    public static void run() {
        // The exception is finally handled here
        try {
            method1();
        } catch (Exception e) {
            System.out.println("Handled in run(): " + e.getMessage());
        }
    }
}
