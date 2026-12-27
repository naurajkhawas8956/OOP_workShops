package workshop4;

import java.util.Scanner;

public class Q9 {

    public static void run(Scanner sc) {
        // Use throw to manually raise an exception for invalid input
        try {
            System.out.print("Enter marks (0-100): ");
            int marks = Integer.parseInt(sc.nextLine().trim());
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks must be between 0 and 100");
            }
            System.out.println("Valid marks: " + marks);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }
}
