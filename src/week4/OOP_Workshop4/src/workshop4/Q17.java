package workshop4;

public class Q17 {

    // Custom checked exception extends Exception
    static class LowBalanceException extends Exception {
        LowBalanceException(String message) {
            super(message);
        }
    }

    // A checked exception must be declared with throws
    static void withdraw(int balance, int amount) throws LowBalanceException {
        if (amount > balance) {
            throw new LowBalanceException("Not enough balance");
        }
    }

    public static void run() {
        // Checked: compiler forces this try-catch
        try {
            withdraw(500, 1000);
        } catch (LowBalanceException e) {
            System.out.println("Checked: " + e.getMessage());
        }

        // Unchecked: compiler allows code without try-catch, caught here only for demo
        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            System.out.println("Unchecked: NullPointerException");
        }
    }
}
