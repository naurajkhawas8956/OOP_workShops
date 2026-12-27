package workshop4;

import java.util.Scanner;

public class Q19 {

    public static void run(Scanner sc) {
        // Keep asking until the user enters a valid number
        while (true) {
            System.out.print("Enter a positive number: ");
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n <= 0) {
                    System.out.println("Number must be positive, try again");
                    continue;
                }
                System.out.println("Thank you, you entered " + n);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, try again");
            }
        }
    }
}
