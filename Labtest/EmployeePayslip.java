import java.util.Scanner;
public class EmployeePayslip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Basic Pay: ");
        double basicPay = sc.nextDouble();
        double DA = 0.5 * basicPay;
        double HRA = 0.2 * basicPay;
        double PF = 0.14 * basicPay;
        double grossPay = basicPay + DA + HRA - PF;
        System.out.println("Dearness Allowance (DA): " + DA);
        System.out.println("House Rent Allowance (HRA): " + HRA);
        System.out.println("Provident Fund (PF): " + PF);
        System.out.println("Gross Pay: " + grossPay);
        sc.close();
    }
}
