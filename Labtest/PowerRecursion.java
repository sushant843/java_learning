import java.util.Scanner;
public class PowerRecursion {
    static int power(int n, int p) {
        if (p == 0)
            return 1;  
        else
            return n * power(n, p - 1);  
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base number (n): ");
        int n = sc.nextInt();
        System.out.print("Enter the exponent (p): ");
        int p = sc.nextInt();
        int result = power(n, p);
        System.out.println(n + " raised to the power " + p + " is: " + result);
    } }
