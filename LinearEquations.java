import java.util.Scanner;
public class LinearEquations {
    public static void main (String args[]) {
        System.out.print("Enter coefficients (a,b,c,d,m,n respectively): ");
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int m = sc.nextInt();
        int n = sc.nextInt();

        double D = a*d - b*c;
        double Dx = m*d - b*n;
        double Dy = a*n - m*c;
        double x = Dx/D;
        double y = Dy/D;

        if(D == 0){
            System.out.println("No Solution");
        } else {
            System.out.println("x = " + x + "\ny = " + y);
        }
    }
}

