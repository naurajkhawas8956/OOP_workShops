package week3;

/*
 Question 5: Runtime polymorphism and method overloading
*/
public class Q5 {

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

        /* Normal version (this one is overridden in the child classes). */
        public double getOverallScore() {
            return getOverallScore(scores);
        }

        /* Overload 1: average of the given scores. */
        public double getOverallScore(int[] scores) {
            int total = 0;
            for (int s : scores) {
                total = total + s;
            }
            return (double) total / scores.length;
        }

        /* Overload 2: weighted average. The weight depends on the level. */
        public double getOverallScore(int[] scores, String level) {
            double weight = 1.0;
            if (level.equals("Intermediate")) {
                weight = 1.1;
            } else if (level.equals("Advanced")) {
                weight = 1.2;
            }
            return getOverallScore(scores) * weight;
        }
    }

    static class BeginnerCompetitor extends XXXCompetitor {
        public BeginnerCompetitor(int id, Name name, String country, int[] scores) {
            super(id, name, "Beginner", country, scores);
        }

        public double getOverallScore() {
            return super.getOverallScore();
        }
    }

    static class IntermediateCompetitor extends XXXCompetitor {
        public IntermediateCompetitor(int id, Name name, String country, int[] scores) {
            super(id, name, "Intermediate", country, scores);
        }

        public double getOverallScore() {
            return super.getOverallScore() * 1.10;
        }
    }

    static class AdvancedCompetitor extends XXXCompetitor {
        public AdvancedCompetitor(int id, Name name, String country, int[] scores) {
            super(id, name, "Advanced", country, scores);
        }

        public double getOverallScore() {
            return super.getOverallScore() * 1.20;
        }
    }

    public static void main(String[] args) {
        int[] scores = { 70, 80, 90 };

        /* Part A: runtime polymorphism. */
        XXXCompetitor c = new AdvancedCompetitor(3, new Name("Hari", "Thapa"), "Nepal", scores);
        System.out.println("Runtime polymorphism: " + c.getOverallScore());

        /* Part B: overloaded methods, both called from the main class. */
        System.out.println("Average of scores: " + c.getOverallScore(scores));
        System.out.println("Weighted average (Advanced): " + c.getOverallScore(scores, "Advanced"));
        System.out.println("Weighted average (Beginner): " + c.getOverallScore(scores, "Beginner"));
    }
}
