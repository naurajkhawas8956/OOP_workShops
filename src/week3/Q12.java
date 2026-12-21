package week3;

import java.util.ArrayList;

/*
 Question 12: instanceof and safe downcasting
 
*/
public class Q12 {

    static class Competitor {
        protected String name;

        public Competitor(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    static class ArcheryCompetitor extends Competitor {
        public ArcheryCompetitor(String name) {
            super(name);
        }

        public String getBowType() {
            return "Recurve";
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

    static class ShootingCompetitor extends Competitor {
        public ShootingCompetitor(String name) {
            super(name);
        }

        public String getWeaponType() {
            return "Air Rifle";
        }
    }

    public static void main(String[] args) {
        ArrayList<Competitor> list = new ArrayList<Competitor>();
        list.add(new ArcheryCompetitor("Ram"));
        list.add(new EsportsCompetitor("Sita"));
        list.add(new ShootingCompetitor("Hari"));

        for (Competitor c : list) {
            /* Check the real type, then downcast, then call the child-only method. */
            if (c instanceof ArcheryCompetitor) {
                ArcheryCompetitor a = (ArcheryCompetitor) c;
                System.out.println(a.getName() + " uses bow: " + a.getBowType());
            } else if (c instanceof EsportsCompetitor) {
                EsportsCompetitor e = (EsportsCompetitor) c;
                System.out.println(e.getName() + " plays: " + e.getGamePlayed());
            } else if (c instanceof ShootingCompetitor) {
                ShootingCompetitor s = (ShootingCompetitor) c;
                System.out.println(s.getName() + " uses weapon: " + s.getWeaponType());
            }
        }
    }
}
