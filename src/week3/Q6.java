package week3;

/*
 Question 6: final field

*/
public class Q6 {

    static class XXXCompetitor {
        private final int competitorID;
        private String name;

        public XXXCompetitor(int competitorID, String name) {
            this.competitorID = competitorID;
            this.name = name;
        }

        public int getCompetitorID() {
            return competitorID;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        
    }

    public static void main(String[] args) {
        XXXCompetitor c = new XXXCompetitor(101, "Ram");
        System.out.println("ID: " + c.getCompetitorID() + ", Name: " + c.getName());

        /* Name is not final, so we can change it. */
        c.setName("Hari");
        System.out.println("Name changed to: " + c.getName());

        
    }
}
