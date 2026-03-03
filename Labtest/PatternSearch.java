import java.util.Scanner;
public class PatternSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the text: ");
        String text = sc.nextLine();
        System.out.print("Enter the pattern to search: ");
        String pattern = sc.nextLine();
        boolean found = false;
        for (int i = 0; i <= text.length() - pattern.length(); i++) {
            int j;
            for (j = 0; j < pattern.length(); j++) {
                if (text.charAt(i + j) != pattern.charAt(j)) {
                    break;
                }
            }
            if (j == pattern.length()) {
                found = true;
                break;
            }
        }
        if (found)
            System.out.println("Pattern found in the text.");
        else
            System.out.println("Pattern not found in the text.");
    }
}
