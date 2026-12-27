package workshop4;

public class Q23 {

    // Two custom exceptions
    static class InvalidNameException extends Exception {
        InvalidNameException(String message) {
            super(message);
        }
    }

    static class InvalidMarksException extends Exception {
        InvalidMarksException(String message) {
            super(message);
        }
    }

    // Validate a student and throw the matching exception
    static void register(String name, int marks) throws InvalidNameException, InvalidMarksException {
        if (name.isEmpty()) {
            throw new InvalidNameException("Name cannot be empty");
        }
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be 0 to 100");
        }
        System.out.println(name + " registered");
    }

    public static void run() {
        // Test one valid and two invalid students
        String[] names = {"Ram", "", "Sita"};
        int[] marks = {80, 70, 150};
        for (int i = 0; i < names.length; i++) {
            try {
                register(names[i], marks[i]);
            } catch (InvalidNameException | InvalidMarksException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
