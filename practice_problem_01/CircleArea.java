package practice_problem_01;

import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double pi = 3.1416;
        double area = pi * radius * radius;
        System.out.println("Area of circle: " + area);
    }
}