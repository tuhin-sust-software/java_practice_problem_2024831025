package practice_problem_01;

import java.util.Scanner;

public class EquilateralTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter arm length: ");
        double arm = sc.nextDouble();

        double sqrt3 = Math.sqrt(3);
        double area = (sqrt3 / 4.0) * arm * arm;
        System.out.println("Area of equilateral triangle: " + area);
    }
}