package workshop4;

public class Q3 {

    public static void run() {
        // Hierarchy: Throwable -> Error, Exception -> RuntimeException (unchecked) and others (checked)
        System.out.println("Throwable");
        System.out.println("  Error: OutOfMemoryError, StackOverflowError");
        System.out.println("  Exception");
        System.out.println("    Checked: IOException -> FileNotFoundException, SQLException");
        System.out.println("    RuntimeException (unchecked): ArithmeticException, NullPointerException,");
        System.out.println("      IndexOutOfBoundsException -> ArrayIndexOutOfBoundsException");

        // Print the real parent classes of one exception
        Class<?> c = ArithmeticException.class;
        while (c != null) {
            System.out.println("-> " + c.getSimpleName());
            c = c.getSuperclass();
        }
    }
}
