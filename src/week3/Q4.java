package week3;

/*
 Question 4: Polymorphism (method overriding)
 
*/
public class Q4 {

    static final class Name {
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

    /* Parent class. */
    static class XXXCompetitor {
        protected int competitorID;
        protected Name name;
        protected String level;
        protected String country;
        protected int[] scores;

        public XXXCompetitor(int competitorID, Name name, String level, String country, int[] scores) {
            this.competitorID = competitorID;
            this.name = name;
            this.level = level;
            this.country = country;
            this.scores = scores;
        }

        public String getName() {
            return name.toString();
        }

        /* Normal version: simple average. */
        public double getOverallScore() {
            int total = 0;
            for (int s : scores) {
                total = total + s;
            }
            return (double) total / scores.length;
        }
    }

    static class BeginnerCompetitor extends XXXCompetitor {
        public BeginnerCompetitor(int id, Name name, String country, int[] scores) {
            super(id, name, "Beginner", country, scores);
        }

        /* Override: Beginner gets the plain average. */
        public double getOverallScore() {
            return super.getOverallScore();
        }
    }

    static class IntermediateCompetitor extends XXXCompetitor {
        public IntermediateCompetitor(int id, Name name, String country, int[] scores) {
            super(id, name, "Intermediate", country, scores);
        }

        /* Override: Intermediate gets 10 percent extra. */
        public double getOverallScore() {
            return super.getOverallScore() * 1.10;
        }
    }

    static class AdvancedCompetitor extends XXXCompetitor {
        public AdvancedCompetitor(int id, Name name, String country, int[] scores) {
            super(id, name, "Advanced", country, scores);
        }

        /* Override: Advanced gets 20 percent extra. */
        public double getOverallScore() {
            return super.getOverallScore() * 1.20;
        }
    }

    public static void main(String[] args) {
        int[] scores = { 70, 80, 90 };

        BeginnerCompetitor b = new BeginnerCompetitor(1, new Name("Ram", "Sharma"), "Nepal", scores);
        IntermediateCompetitor i = new IntermediateCompetitor(2, new Name("Sita", "Rai"), "Nepal", scores);
        AdvancedCompetitor a = new AdvancedCompetitor(3, new Name("Hari", "Thapa"), "Nepal", scores);

        /* Same scores, but different result because each class has its own version. */
        System.out.println(b.getName() + " (Beginner): " + b.getOverallScore());
        System.out.println(i.getName() + " (Intermediate): " + i.getOverallScore());
        System.out.println(a.getName() + " (Advanced): " + a.getOverallScore());
    }
}
