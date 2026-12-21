package week3;


public class Q11 {

    static class XXXCompetitor {
        public double getOverallScore() {
            return 75.0;
        }
    }

    static class AdvancedCompetitor extends XXXCompetitor {
        public double getOverallScore() {
            return 90.0;
        }

        /* Child-only method. */
        public void extraTraining() {
            System.out.println("Advanced competitor is doing extra training.");
        }
    }

    public static void main(String[] args) {
        /* Upcasting first. */
        XXXCompetitor c = new AdvancedCompetitor();

        /* c.extraTraining() would not compile, so we downcast. */
        ((AdvancedCompetitor) c).extraTraining();

        /* Or we can store it in a child reference first. */
        AdvancedCompetitor a = (AdvancedCompetitor) c;
        a.extraTraining();
        System.out.println("Overall score: " + a.getOverallScore());
    }
}
