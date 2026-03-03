import java.util.Scanner;
public class LinearEquationSolver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();
        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();
        System.out.print("Enter value of m: ");
        double m = sc.nextDouble();
        System.out.print("Enter value of c: ");
        double c = sc.nextDouble();
        System.out.print("Enter value of d: ");
        double d = sc.nextDouble();
        System.out.print("Enter value of n: ");
        double n = sc.nextDouble();
        double D = a * d - b * c;
        if (D == 0) {
            if ((m * d - b * n) == 0 && (a * n - m * c) == 0) {
                System.out.println("Infinite Solutions.");
            } else {
                System.out.println("No Solution.");
            }
        } else {
            double x = (m * d - b * n) / D;
            double y = (a * n - m * c) / D;
            System.out.println("Solution of the equations:");
            System.out.println("x = " + x);
            System.out.println("y = " + y);
        }
        sc.close();
    }
}
