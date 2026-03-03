import java.util.Scanner;
public class DivisibleBy7 {
    public static void main (String args[]) {
        int sum = 0;
        int i = 100;
        int count = 0;

        while(i < 200) {
            if(i % 7 == 0) {
                sum += i;
                count++;
                i += 7;
            } else {
                i++;
            }
        }

        System.out.println("The sum of all integers greater than 100 and less than 200 that are divisible by 7 = " + sum);
        System.out.println("The number of all integers greater than 100 and less than 200 that are divisible by 7 = " + count);
    }
}
