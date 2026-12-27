package workshop4;

public class Q18 {

    // Throw InvalidAgeException if age is below 18
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above, got " + age);
        }
        System.out.println("Age " + age + " is valid");
    }

    public static void run() {
        // Test with a valid and an invalid age
        try {
            checkAge(20);
            checkAge(15);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
