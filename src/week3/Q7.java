package week3;

/*
 Question 7: final method

*/
public class Q7 {

    static class CompetitionRules {
        /* final method: no child class can change it. */
        public final void displayRules() {
            System.out.println("Rule 1: Be on time.");
            System.out.println("Rule 2: Play fair.");
            System.out.println("Rule 3: Respect the judges.");
        }
    }

    static class ArcheryRules extends CompetitionRules {
        
    }

    public static void main(String[] args) {
        CompetitionRules r = new CompetitionRules();
        r.displayRules();

        /* The child class can still use the method, it just cannot change it. */
        ArcheryRules a = new ArcheryRules();
        System.out.println("\nArchery uses the same rules:");
        a.displayRules();
    }
}
