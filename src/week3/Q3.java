package week3;

/*
 Question 3: Immutable object
 
*/
public class Q3 {

    static final class Name {
        private final String firstName;
        private final String lastName;

        public Name(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String toString() {
            return firstName + " " + lastName;
        }
    }

    public static void main(String[] args) {
        Name n = new Name("Ram", "Sharma");
        System.out.println("Name after creation: " + n);

        

        Name n2 = new Name("Hari", "Sharma");
        System.out.println("Old object is still: " + n);
        System.out.println("New object is: " + n2);
    }
}
