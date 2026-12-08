package practice_problem_01_contd;

import java.util.Scanner;

public class CheckPositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("Positive integer");
        } else {
            System.out.println("Not a positive integer");
        }
    }
}