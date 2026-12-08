package practice_problem_02;

public class SeriesAndSum {
    public static void main(String[] args) {
        // --- Series 1: 2, 4, 6, ..., 20 ---
        System.out.println("=== Series 1 (2 to 20) ===");

        // Using for loop
        int sum1For = 0;
        System.out.print("For loop: ");
        for (int i = 2; i <= 20; i = i + 2) {
            System.out.print(i + " ");
            sum1For = sum1For + i;
        }
        System.out.println("\nSum (for): " + sum1For);

        // Using while loop
        int sum1While = 0;
        int w1 = 2;
        System.out.print("While loop: ");
        while (w1 <= 20) {
            System.out.print(w1 + " ");
            sum1While = sum1While + w1;
            w1 = w1 + 2;
        }
        System.out.println("\nSum (while): " + sum1While);

        // Using do-while loop
        int sum1Do = 0;
        int d1 = 2;
        System.out.print("Do-while loop: ");
        do {
            System.out.print(d1 + " ");
            sum1Do = sum1Do + d1;
            d1 = d1 + 2;
        } while (d1 <= 20);
        System.out.println("\nSum (do-while): " + sum1Do);

        // --- Series 2: 1, 3, 5, ..., 19 ---
        System.out.println("\n=== Series 2 (1 to 19) ===");

        // Using for loop
        int sum2For = 0;
        System.out.print("For loop: ");
        for (int i = 1; i <= 19; i = i + 2) {
            System.out.print(i + " ");
            sum2For = sum2For + i;
        }
        System.out.println("\nSum (for): " + sum2For);

        // Using while loop
        int sum2While = 0;
        int w2 = 1;
        System.out.print("While loop: ");
        while (w2 <= 19) {
            System.out.print(w2 + " ");
            sum2While = sum2While + w2;
            w2 = w2 + 2;
        }
        System.out.println("\nSum (while): " + sum2While);

        // Using do-while loop
        int sum2Do = 0;
        int d2 = 1;
        System.out.print("Do-while loop: ");
        do {
            System.out.print(d2 + " ");
            sum2Do = sum2Do + d2;
            d2 = d2 + 2;
        } while (d2 <= 19);
        System.out.println("\nSum (do-while): " + sum2Do);
    }
}