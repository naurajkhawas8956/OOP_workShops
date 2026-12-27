package workshop4;

public class Q25 {

    // throws declares that the method may raise an exception
    static void checkVote(int age) throws Exception {
        if (age < 18) {
            // throw actually creates and raises the exception
            throw new Exception("Not eligible to vote");
        }
        System.out.println("Eligible to vote");
    }

    public static void run() {
        // Handle the exception from checkVote
        try {
            checkVote(16);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
