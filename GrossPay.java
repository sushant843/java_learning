import java.util.Scanner;

public class GrossPay {
    public static void main (String args[]) {
        System.out.println("Enter a number(>=0): ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int DA = (n*50)/100;
        int HRA = (n*20)/100;
        int PFA = (n*14)/100;
        int Gross_Pay = n + DA + HRA + PFA;

        System.out.println("Gross Pay = " + Gross_Pay);
    }
}

