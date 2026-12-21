package week3;

/*
 Question 8: Upcasting
 
*/
public class Q8 {

    static class XXXCompetitor {
        protected int[] scores;

        public XXXCompetitor(int[] scores) {
            this.scores = scores;
        }

        public double getOverallScore() {
            int total = 0;
            for (int s : scores) {
                total = total + s;
            }
            return (double) total / scores.length;
        }
    }

    static class AdvancedCompetitor extends XXXCompetitor {
        public AdvancedCompetitor(int[] scores) {
            super(scores);
        }

        /* Overridden method. */
        public double getOverallScore() {
            return super.getOverallScore() * 1.20;
        }

        /* Child-only method. */
        public void extraTraining() {
            System.out.println("Advanced competitor is doing extra training.");
        }
    }

    public static void main(String[] args) {
        /* Upcasting. */
        XXXCompetitor c = new AdvancedCompetitor(new int[] { 70, 80, 90 });

        /* Calls the AdvancedCompetitor version (runtime polymorphism). */
        System.out.println("Overall score: " + c.getOverallScore());

        
    }
}
