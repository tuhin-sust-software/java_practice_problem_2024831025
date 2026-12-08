package practice_problem_03_contd;

public class FibonacciSeries {
    public static void main(String[] args) {
        int a = 0;
        int b = 1;

        System.out.print(a + ", " + b);

        for (int i = 3; i <= 12; i++) {
            int next = a + b;
            System.out.print(", " + next);
            a = b;
            b = next;
        }
        System.out.println();
    }
}