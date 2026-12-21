package week3;

/*
 Question 2: Validation in setters
 
*/
public class Q2 {

    static class Name {
        private final String firstName;
        private final String lastName;

        public Name(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public String toString() {
            return firstName + " " + lastName;
        }
    }

    static class XXXCompetitor {
        private int competitorID;
        private Name name;
        private String level;
        private String country;
        private int[] scores;

        /* The constructor uses the setters, so the validation also works here. */
        public XXXCompetitor(int competitorID, Name name, String level, String country, int[] scores) {
            setCompetitorID(competitorID);
            this.name = name;
            setLevel(level);
            this.country = country;
            this.scores = scores;
        }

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

        /* Validation: ID must not be negative. */
        public void setCompetitorID(int competitorID) {
            if (competitorID < 0) {
                throw new IllegalArgumentException("competitorID cannot be negative: " + competitorID);
            }
            this.competitorID = competitorID;
        }

        public void setName(Name name) {
            this.name = name;
        }

        /* Validation: level must be one of the three allowed words. */
        public void setLevel(String level) {
            if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
                this.level = level;
            } else {
                throw new IllegalArgumentException("Invalid level: " + level);
            }
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public double getOverallScore() {
            int total = 0;
            for (int s : scores) {
                total = total + s;
            }
            return (double) total / scores.length;
        }
    }

    public static void main(String[] args) {
        XXXCompetitor c = new XXXCompetitor(5, new Name("Sita", "Rai"), "Beginner", "Nepal", new int[] { 60, 75, 80 });
        System.out.println("Created: ID " + c.getCompetitorID() + ", level " + c.getLevel());

        /* Test 1: a valid level. */
        c.setLevel("Advanced");
        System.out.println("Level changed to: " + c.getLevel());

        /* Test 2: an invalid level. The catch block handles the error. */
        try {
            c.setLevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        /* Test 3: a negative ID. */
        try {
            c.setCompetitorID(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        /* The old values are still safe. */
        System.out.println("Level now: " + c.getLevel() + ", ID now: " + c.getCompetitorID());
    }
}
