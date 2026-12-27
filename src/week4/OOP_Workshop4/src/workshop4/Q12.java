package workshop4;

public class Q12 {

    // finally runs before the value is returned from try
    static String fromTry() {
        try {
            return "returned from try";
        } finally {
            System.out.println("finally runs after return in try");
        }
    }

    // finally also runs before the value is returned from catch
    static String fromCatch() {
        try {
            throw new RuntimeException();
        } catch (RuntimeException e) {
            return "returned from catch";
        } finally {
            System.out.println("finally runs after return in catch");
        }
    }

    public static void run() {
        // Call both methods and print their results
        System.out.println(fromTry());
        System.out.println(fromCatch());
    }
}
