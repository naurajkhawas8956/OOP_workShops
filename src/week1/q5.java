package week1;

import java.util.Scanner;
public class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of one side of the square: ");
        double side = sc.nextDouble();
        double area = side * side;
        System.out.println("Area of square: " + area);
        sc.close();
    }
}
