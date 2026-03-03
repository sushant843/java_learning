import java.util.Scanner;
public class ExtractString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.print("Enter starting position (n): ");
        int n = sc.nextInt();
        System.out.print("Enter number of characters to extract (m): ");
        int m = sc.nextInt();
        String result = "";
        for (int i = n - 1; i < n - 1 + m && i < str.length(); i++) {
            result = result + str.charAt(i);
        }
        System.out.println("Extracted portion: " + result);
    }
}
