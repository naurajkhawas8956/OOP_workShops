package workshop4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q21 {

    public static void run() {
        // finally closes the file even if reading fails
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("sample.txt"));
            System.out.println("First line: " + reader.readLine());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("File closed in finally");
                }
            } catch (IOException e) {
                System.out.println("Could not close file");
            }
        }
    }
}
