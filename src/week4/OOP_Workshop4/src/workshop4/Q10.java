package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Q10 {

    // throws tells the caller that this method may raise an exception
    static void readFile(String name) throws IOException {
        new FileReader(name).close();
    }

    public static void run() {
        // The calling method handles the exception
        try {
            readFile("missing.txt");
        } catch (IOException e) {
            System.out.println("Handled in caller: " + e.getMessage());
        }
    }
}
