package week3;

/*
 Question 1: Encapsulation
 
*/
public class Q1 {

    /* Name class: keeps the first name and the last name of a person. */
    static class Name {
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

    /* XXXCompetitor class: all fields are private (encapsulation). */
    static class XXXCompetitor {
        private int competitorID;
        private Name name;
        private String level;
        private String country;
        private int[] scores;

        public XXXCompetitor(int competitorID, Name name, String level, String country, int[] scores) {
            this.competitorID = competitorID;
            this.name = name;
            this.level = level;
            this.country = country;
            this.scores = scores;
        }

        /* Getters: they only return the value. */
        public int getCompetitorID() {
            return competitorID;
        }

        public Name getName() {
            return name;
        }

        public String getLevel() {
            return level;
        }

        public String getCountry() {
            return country;
        }

        /* Setters: they change the value. */
        public void setCompetitorID(int competitorID) {
            this.competitorID = competitorID;
        }

        public void setName(Name name) {
            this.name = name;
        }

        public void setLevel(String level) {
            this.level = level;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        /* Overall score = average of all the scores. */
        public double getOverallScore() {
            int total = 0;
            for (int s : scores) {
                total = total + s;
            }
            return (double) total / scores.length;
        }
    }

    public static void main(String[] args) {
        /* Create an object. */
        XXXCompetitor c = new XXXCompetitor(1, new Name("Ram", "Sharma"), "Beginner", "Nepal", new int[] { 70, 80, 90 });

        System.out.println("Before update:");
        System.out.println("ID: " + c.getCompetitorID());
        System.out.println("Name: " + c.getName());
        System.out.println("Level: " + c.getLevel());
        System.out.println("Country: " + c.getCountry());
        System.out.println("Overall score: " + c.getOverallScore());

        /* Update only the allowed fields using setters. */
        c.setLevel("Intermediate");
        c.setCountry("India");
        c.setName(new Name("Hari", "Thapa"));

        System.out.println("\nAfter update:");
        System.out.println("ID: " + c.getCompetitorID());
        System.out.println("Name: " + c.getName());
        System.out.println("Level: " + c.getLevel());
        System.out.println("Country: " + c.getCountry());


    }
}
