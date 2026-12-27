package workshop4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // One Scanner is shared by all questions that need input
        Scanner sc = new Scanner(System.in);

        // Run every question one by one
        System.out.println("\n--- Question 1 ---");
        Q1.run();
        System.out.println("\n--- Question 2 ---");
        Q2.run();
        System.out.println("\n--- Question 3 ---");
        Q3.run();
        System.out.println("\n--- Question 4 ---");
        Q4.run();
        System.out.println("\n--- Question 5 ---");
        Q5.run();
        System.out.println("\n--- Question 6 ---");
        Q6.run(sc);
        System.out.println("\n--- Question 7 ---");
        Q7.run();
        System.out.println("\n--- Question 8 ---");
        Q8.run();
        System.out.println("\n--- Question 9 ---");
        Q9.run(sc);
        System.out.println("\n--- Question 10 ---");
        Q10.run();
        System.out.println("\n--- Question 11 ---");
        Q11.run();
        System.out.println("\n--- Question 12 ---");
        Q12.run();
        System.out.println("\n--- Question 13 ---");
        Q13.run();
        System.out.println("\n--- Question 14 ---");
        Q14.run();
        System.out.println("\n--- Question 15 ---");
        Q15.run();
        System.out.println("\n--- Question 16 ---");
        Q16.run();
        System.out.println("\n--- Question 17 ---");
        Q17.run();
        System.out.println("\n--- Question 18 ---");
        Q18.run();
        System.out.println("\n--- Question 19 ---");
        Q19.run(sc);
        System.out.println("\n--- Question 20 ---");
        Q20.run();
        System.out.println("\n--- Question 21 ---");
        Q21.run();
        System.out.println("\n--- Question 22 ---");
        Q22.run(sc);
        System.out.println("\n--- Question 23 ---");
        Q23.run();
        System.out.println("\n--- Question 24 ---");
        Q24.run();
        System.out.println("\n--- Question 25 ---");
        Q25.run();

        sc.close();
    }
}
