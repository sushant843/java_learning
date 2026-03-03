import java.util.Scanner;
public class PrimeCheck {
    public static void main (String[] args) {
        System.out.println("Enter a number(>=0): ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean isPrime = true;
        if(n == 0 || n == 1) {
            isPrime = false;
        } else {
            for(int i = 2 ; i <= Math.sqrt(n) ; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        if(isPrime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }
    }
}
