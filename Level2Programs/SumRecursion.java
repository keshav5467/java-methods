import java.util.Scanner;

public class SumRecursion {
    public static int sumRecursive(int n) {
        if (n == 0) return 0;
        return n + sumRecursive(n - 1);
    }

    public static int sumFormula(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Not a natural number");
            return;
        }
        int sumR = sumRecursive(n);
        int sumF = sumFormula(n);
        System.out.println("Recursive Sum = " + sumR);
        System.out.println("Formula Sum = " + sumF);
        System.out.println("Both results are equal: " + (sumR == sumF));
    }
}
