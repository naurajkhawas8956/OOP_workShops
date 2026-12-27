package workshop4;

public class Q24 {

    public static void run() {
        // A bad value is skipped, so the program continues instead of crashing
        String[] values = {"10", "20", "xyz", "30"};
        int total = 0;
        for (String value : values) {
            try {
                total += Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Skipped invalid value: " + value);
            }
        }
        System.out.println("Total: " + total);
    }
}
