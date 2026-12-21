package week3;

import java.util.ArrayList;

/*
 Question 10: Upcasting many objects into one ArrayList
 
*/
public class Q10 {

    static class Competitor {
        protected String name;
        protected String country;

        public Competitor(String name, String country) {
            this.name = name;
            this.country = country;
        }

        public String getFullDetails() {
            return "Name: " + name + ", Country: " + country;
        }
    }

    static class ArcheryCompetitor extends Competitor {
        private String bowType;

        public ArcheryCompetitor(String name, String country, String bowType) {
            super(name, country);
            this.bowType = bowType;
        }

        public String getFullDetails() {
            return super.getFullDetails() + ", Sport: Archery, Bow: " + bowType;
        }
    }

    static class EsportsCompetitor extends Competitor {
        private String gamePlayed;

        public EsportsCompetitor(String name, String country, String gamePlayed) {
            super(name, country);
            this.gamePlayed = gamePlayed;
        }

        public String getFullDetails() {
            return super.getFullDetails() + ", Sport: Esports, Game: " + gamePlayed;
        }
    }

    static class ShootingCompetitor extends Competitor {
        private String weaponType;

        public ShootingCompetitor(String name, String country, String weaponType) {
            super(name, country);
            this.weaponType = weaponType;
        }

        public String getFullDetails() {
            return super.getFullDetails() + ", Sport: Shooting, Weapon: " + weaponType;
        }
    }

    public static void main(String[] args) {
        /* The list holds Competitor, so every child object is upcast automatically. */
        ArrayList<Competitor> list = new ArrayList<Competitor>();
        list.add(new ArcheryCompetitor("Ram", "Nepal", "Recurve"));
        list.add(new EsportsCompetitor("Sita", "India", "Valorant"));
        list.add(new ShootingCompetitor("Hari", "UK", "Air Rifle"));

        /* Go through the list one by one and print the details. */
        for (Competitor c : list) {
            System.out.println(c.getFullDetails());
        }
    }
}
