package practice_problem_01;

import java.util.Scanner;

public class BallVolume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double pi = 3.1416;
        double volume = (4.0 / 3.0) * pi * radius * radius * radius;
        System.out.println("Volume of ball: " + volume);
    }
}