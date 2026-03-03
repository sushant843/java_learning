import java.util.Scanner;
public class PerfectNumber {
    public static void main (String[] args) {
        System.out.println("Enter a number(>=0): ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1; i < n; i++) {
            int x = n % i;
            if (x == 0) {
                sum += i;
            }
        }
        if(sum == n) {
            System.out.println("The entered number is Perfect Number");
        } else {
            System.out.println("The entered number is not Perfect Number");
        }
    }
}

