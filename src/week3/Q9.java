package week3;

/*
 Question 9: Upcasting with Competitor and ArcheryCompetitor
*/
public class Q9 {

    static class Competitor {
        protected String name;
        protected int score;

        public Competitor(String name, int score) {
            this.name = name;
            this.score = score;
        }

        public double getOverallScore() {
            return score;
        }
    }

    static class ArcheryCompetitor extends Competitor {
        private String bowType;

        public ArcheryCompetitor(String name, int score, String bowType) {
            super(name, score);
            this.bowType = bowType;
        }

        /* Overridden: archery adds 5 bonus points. */
        public double getOverallScore() {
            return score + 5;
        }

        /* Method only in ArcheryCompetitor. */
        public String getBowType() {
            return bowType;
        }
    }

    public static void main(String[] args) {
        /* Create an ArcheryCompetitor object and store it in a Competitor reference (upcasting). */
        Competitor c = new ArcheryCompetitor("Ram", 80, "Recurve");

        /* This calls the ArcheryCompetitor version of the method. Output: 85.0 */
        System.out.println("Overall score: " + c.getOverallScore());

        
    }
}
