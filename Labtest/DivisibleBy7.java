public class DivisibleBy7 {
    public static void main(String[] args) {
        int count = 0;
        int sum = 0;
        for (int i = 101; i < 200; i++) {
            if (i % 7 == 0) {
                count++;
                sum += i;
            }
        }
        System.out.println("Count of numbers divisible by 7 between 100 and 200: " + count);
        System.out.println("Sum of numbers divisible by 7 between 100 and 200: " + sum);
    }
}
