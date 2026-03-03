public class PalindromeNumber {
    public static void main(String[] args) {
        int n = 121;    // fixed value, can also take input
        int temp = n;
        int rev = 0;
        while (n > 0) {
            int digit = n % 10;      
            rev = rev * 10 + digit;  
            n = n / 10;              
        }
        if (temp == rev) {
            System.out.println(temp + " is a Palindrome Number.");
        } else {
            System.out.println(temp + " is NOT a Palindrome Number.");
        }
    }
}
