package week1;

import java.util.Scanner;
public class q7 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();
        System.out.print("Enter rate of interest (%): ");
        double rate = sc.nextDouble();
        System.out.print("Enter time period (years): ");
        double time = sc.nextDouble();
        double interest = (principal * rate * time) / 100;
        System.out.println("Simple interest: " + interest);
        sc.close();
    }
}
