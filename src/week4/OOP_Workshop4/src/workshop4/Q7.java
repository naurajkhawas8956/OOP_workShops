package workshop4;

public class Q7 {

    public static void run() {
        // Each catch block handles a different exception
        String[] inputs = {"0", "abc", "5"};
        for (String input : inputs) {
            try {
                int[] data = new int[3];
                int n = Integer.parseInt(input);
                data[n] = 10 / n;
            } catch (ArithmeticException e) {
                System.out.println(input + ": division by zero");
            } catch (NumberFormatException e) {
                System.out.println(input + ": not a number");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println(input + ": invalid array index");
            }
        }
    }
}
