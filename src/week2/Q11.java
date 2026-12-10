package week2;

// Q11: Multiple inheritance using interfaces.
public class Q11 {

    // Interface for reading.
    interface Readable {
        void read();
    }

    // Interface for writing.
    interface Writable {
        void write();
    }

    // Java does not allow extending many classes, but a class can implement many interfaces.
    static class Book implements Readable, Writable {
        @Override
        public void read() {
            System.out.println("Reading the book.");
        }

        @Override
        public void write() {
            System.out.println("Writing in the book.");
        }
    }

    public static void main(String[] args) {
        // Call both methods on the Book object.
        Book book = new Book();
        book.read();
        book.write();
    }
}
