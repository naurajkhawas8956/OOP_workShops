package workshop4;

public class Q20 {

    // Wrap the original exception inside a new one
    static void loadData() throws Exception {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            throw new Exception("Failed to load data", e);
        }
    }

    public static void run() {
        // Print the message and the original cause
        try {
            loadData();
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
