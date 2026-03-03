import java.util.Scanner;
public class Palindrome {
    public static void main (String[] args) {
        System.out.println("Enter a number(>=0): ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int z = n;
        int i = 0;
        while(n > 0) {
            int r = n % 10;
            i = i * 10 + r;
            n = n / 10;
        }
        if(i == z) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }
    }
}

