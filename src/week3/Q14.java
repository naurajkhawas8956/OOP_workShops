package week3;

/*
 Question 14: ClassCastException

 
*/
public class Q14 {

    static class Competitor {
        protected String name;

        public Competitor(String name) {
            this.name = name;
        }
    }

    static class ArcheryCompetitor extends Competitor {
        public ArcheryCompetitor(String name) {
            super(name);
        }
    }

    static class EsportsCompetitor extends Competitor {
        public EsportsCompetitor(String name) {
            super(name);
        }

        public String getGamePlayed() {
            return "Valorant";
        }
    }

    public static void main(String[] args) {
        /* The real object is ArcheryCompetitor. */
        Competitor c = new ArcheryCompetitor("Ram");

        try {
            /* Wrong downcast: compiles fine, but fails at runtime. */
            EsportsCompetitor e = (EsportsCompetitor) c;
            System.out.println(e.getGamePlayed());
        } catch (ClassCastException ex) {
            System.out.println("Error: cannot downcast ArcheryCompetitor to EsportsCompetitor.");
            System.out.println("Details: " + ex.getMessage());
        }

        System.out.println("Program is still running after the error.");
    }
}
