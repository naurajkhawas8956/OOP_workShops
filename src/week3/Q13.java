package week3;

/*
 Question 13: Upcast an EsportsCompetitor, then safely downcast it back
*/
public class Q13 {

    static class Competitor {
        protected String name;

        public Competitor(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    static class EsportsCompetitor extends Competitor {
        private String gamePlayed;

        public EsportsCompetitor(String name, String gamePlayed) {
            super(name);
            this.gamePlayed = gamePlayed;
        }

        public String getGamePlayed() {
            return gamePlayed;
        }
    }

    public static void main(String[] args) {
        /* Step 1: upcast. */
        Competitor c = new EsportsCompetitor("Sita", "Valorant");

        /* Step 2: use instanceof to check before downcasting. */
        if (c instanceof EsportsCompetitor) {
            /* Step 3: safe downcast. */
            EsportsCompetitor e = (EsportsCompetitor) c;
            System.out.println(e.getName() + " plays " + e.getGamePlayed());
        } else {
            System.out.println("This is not an EsportsCompetitor.");
        }
    }
}
