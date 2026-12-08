package practice_problem_03;

import java.util.Scanner;

public class MedalCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grade (e.g. 3.6): ");
        double grade = sc.nextDouble();

        System.out.print("Completed semester? (true/false): ");
        boolean completed = sc.nextBoolean();

        if (completed == true) {
            if (grade >= 3.5) {
                System.out.println("Congratulations! You get a medal.");
            } else {
                System.out.println("Semester completed, but grade is below 3.5. No medal.");
            }
        } else {
            System.out.println("Semester not completed. No medal.");
        }
    }
}