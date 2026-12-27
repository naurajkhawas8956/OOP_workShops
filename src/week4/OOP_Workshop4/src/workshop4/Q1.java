package workshop4;

public class Q1 {

    // This method calls itself forever to cause StackOverflowError
    static void recurse() {
        recurse();
    }

    public static void run() {
        // An Exception is a problem that the program can usually handle
        try {
            throw new Exception("Something went wrong");
        } catch (Exception e) {
            System.out.println("Exception handled: " + e.getMessage());
        }

        // An Error is a serious JVM problem that we normally should not handle (caught here only for demo)
        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("Error occurred: StackOverflowError");
        }
    }
}
