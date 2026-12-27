package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Q5 {

    public static void run() {
        // Checked exception: the compiler forces us to handle it
        try {
            new FileReader("missing.txt").close();
        } catch (IOException e) {
            System.out.println("Checked: " + e.getClass().getSimpleName());
        }

        // Unchecked exception: happens at runtime, compiler does not force handling
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Unchecked: " + e.getClass().getSimpleName());
        }
    }
}
