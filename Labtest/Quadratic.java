public class Quadratic {
    public static void main(String[] args) {
        double a = 3, b = -3, c = 4;
        double d = Math.sqrt(b*b - 4*a*c);
        double r1 = (-b + d) / (2*a);
        double r2 = (-b - d) / (2*a);
        System.out.println("Root 1 = " + r1);
        System.out.println("Root 2 = " + r2);
    }
}
