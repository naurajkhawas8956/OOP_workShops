package workshop4;

import java.util.Scanner;

public class Q6 {

    // Custom exception for negative numbers
    static class NegativeNumberException extends Exception {
        NegativeNumberException(String message) {
            super(message);
        }
    }

    public static void run(Scanner sc) {
        // Read a number and throw the custom exception if it is negative
        try {
            System.out.print("Enter an integer: ");
            int n = Integer.parseInt(sc.nextLine().trim());
            if (n < 0) {
                throw new NegativeNumberException("Negative number not allowed: " + n);
            }
            System.out.println("You entered: " + n);
        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("That is not an integer");
        }
    }
}
