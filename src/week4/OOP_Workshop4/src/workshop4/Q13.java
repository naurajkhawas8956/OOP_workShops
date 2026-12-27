package workshop4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q13 {

    public static void run() {
        // try-with-resources closes the reader automatically
        try (BufferedReader reader = new BufferedReader(new FileReader("sample.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
    }
}
