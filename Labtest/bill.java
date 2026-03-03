public class bill {
    public static void main(String[] args) {
        int units = 720;
        int bill = 0;
        if (units <= 200)
            bill = units * 0;
        else if (units <= 400)
            bill = units * 5;
        else if (units <= 600)
            bill = units * 7;
        else if (units <= 800)
            bill = units * 9;
        else
            bill = units * 11;
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: " + bill);
    }
}
