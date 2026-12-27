package workshop4;

public class Q14 {

    public static void run() {
        // Multi-catch handles two exception types in one block
        String[] inputs = {"0", "abc"};
        for (String input : inputs) {
            try {
                System.out.println(10 / Integer.parseInt(input));
            } catch (ArithmeticException | NumberFormatException e) {
                System.out.println("Caught: " + e.getClass().getSimpleName());
            }
        }
    }
}
