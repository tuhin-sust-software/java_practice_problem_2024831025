package practice_problem_01_contd;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first integer (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second integer (b): ");
        int b = sc.nextInt();

        System.out.print("Enter operator (+, -, *, /): ");
        char ch = sc.next().charAt(0);

        if (ch == '+') {
            System.out.println("Result: " + (a + b));
        } else if (ch == '-') {
            System.out.println("Result: " + (a - b));
        } else if (ch == '*') {
            System.out.println("Result: " + (a * b));
        } else if (ch == '/') {
            if (b != 0) {
                System.out.println("Result: " + ((double) a / b));
            } else {
                System.out.println("Cannot divide by zero");
            }
        } else {
            System.out.println("Invalid operator");
        }
    }
}