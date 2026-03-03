import java.util.Scanner;
public class ReverseNumberDigits {
    public static void main (String[] args) {
        System.out.println("Enter a number(>=0): ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n == 0) {
            System.out.print(0);
        }
        while(n > 0) {
            int x = n % 10;
            System.out.print(x);
            n = n / 10;
        }
    }
}

