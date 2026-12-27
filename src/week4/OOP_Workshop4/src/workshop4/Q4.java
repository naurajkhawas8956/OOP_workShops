package workshop4;

public class Q4 {

    public static void run() {
        // One try block can have handlers for many exception types
        for (int choice = 1; choice <= 3; choice++) {
            try {
                if (choice == 1) {
                    System.out.println(5 / 0);
                } else if (choice == 2) {
                    int[] numbers = new int[2];
                    System.out.println(numbers[5]);
                } else {
                    String text = null;
                    System.out.println(text.length());
                }
            } catch (ArithmeticException e) {
                System.out.println("ArithmeticException caught");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("ArrayIndexOutOfBoundsException caught");
            } catch (NullPointerException e) {
                System.out.println("NullPointerException caught");
            }
        }
    }
}
