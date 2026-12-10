package practice_problem_08_c;

import java.util.Scanner;

public class CgpaCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int students = 5;
        int subjects = 5;

        double[][] gradePoints = new double[students][subjects];
        double[] credits = new double[subjects];

        for (int j = 0; j < subjects; j++) {
            System.out.print("Enter credit for subject " + (j + 1) + ": ");
            credits[j] = sc.nextDouble();
        }

        for (int i = 0; i < students; i++) {
            System.out.println("Student " + (i + 1) + ":");
            for (int j = 0; j < subjects; j++) {
                System.out.print("Enter grade point for subject " + (j + 1) + ": ");
                gradePoints[i][j] = sc.nextDouble();
            }
        }

        for (int i = 0; i < students; i++) {
            double weightedSum = 0.0;
            double totalCredits = 0.0;

            for (int j = 0; j < subjects; j++) {
                weightedSum = weightedSum + (gradePoints[i][j] * credits[j]);
                totalCredits = totalCredits + credits[j];
            }

            double cgpa = weightedSum / totalCredits;
            System.out.println("Student " + (i + 1) + " CGPA: " + cgpa);
        }
    }
}



//add all practice problem//