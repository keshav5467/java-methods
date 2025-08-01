import java.util.Scanner;

public class Quadratic {
    public static double[] findRoots(double a, double b, double c) {
        double delta = b*b - 4*a*c;
        if (delta < 0) return new double[]{};
        if (delta == 0) return new double[]{-b / (2*a)};
        double root1 = (-b + Math.sqrt(delta)) / (2*a);
        double root2 = (-b - Math.sqrt(delta)) / (2*a);
        return new double[]{root1, root2};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a, b, c: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        double[] roots = findRoots(a, b, c);
        if (roots.length == 0) System.out.println("No Real Roots");
        else if (roots.length == 1) System.out.println("One Root: " + roots[0]);
        else System.out.println("Roots: " + roots[0] + " , " + roots[1]);
    }
}
